
import { useEffect, useState } from 'react'
import { apiRequest, getErrorMessage } from '../services/api'

function DoctorDashboard({ user, onLogout }) {
    const token = user?.token

    const [appointments, setAppointments] = useState([])
    const [selectedDate, setSelectedDate] = useState('')
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    async function loadAppointments(date = '') {
        try {
            setLoading(true)
            setError('')

            const query = date
                ? `?date=${encodeURIComponent(date)}`
                : ''

            const data = await apiRequest(
                `/doctors/me/appointments${query}`,
                token,
            )

            setAppointments(Array.isArray(data) ? data : [])
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setLoading(false)
        }
    }

    useEffect(() => {
        loadAppointments()
    }, [])

    const styles = {
        page: {
            minHeight: '100vh',
            padding: '30px',
            background: '#f4f6fa',
            color: '#263247',
            fontFamily: 'Arial, sans-serif',
        },
        card: {
            background: '#fff',
            padding: '22px',
            borderRadius: '12px',
            marginBottom: '22px',
            boxShadow: '0 2px 10px rgba(0,0,0,0.06)',
        },
        button: {
            padding: '10px 17px',
            background: '#2563eb',
            color: '#fff',
            border: 'none',
            borderRadius: '7px',
            cursor: 'pointer',
        },
        input: {
            padding: '10px',
            border: '1px solid #d5dce5',
            borderRadius: '7px',
        },
        table: {
            width: '100%',
            borderCollapse: 'collapse',
            textAlign: 'left',
        },
        cell: {
            padding: '12px',
            borderBottom: '1px solid #e5e7eb',
        },
    }

    return (
        <main style={styles.page}>
            <header style={{
                display: 'flex',
                justifyContent: 'space-between',
                alignItems: 'center',
                flexWrap: 'wrap',
                gap: '15px',
                marginBottom: '25px',
            }}>
                <div>
                    <h1>Hospital OPD</h1>
                    <p>Doctor Dashboard</p>
                    <p>Signed in as {user?.email}</p>
                </div>

                <button
                    style={{ ...styles.button, background: '#dc2626' }}
                    onClick={onLogout}
                >
                    Logout
                </button>
            </header>

            {error && (
                <div style={{
                    ...styles.card,
                    background: '#fee2e2',
                    color: '#b91c1c',
                }}>
                    {error}
                </div>
            )}

            <section style={styles.card}>
                <h2>My Appointments</h2>

                <div style={{
                    display: 'flex',
                    gap: '12px',
                    flexWrap: 'wrap',
                    alignItems: 'center',
                    marginBottom: '20px',
                }}>
                    <label htmlFor="appointmentDate">
                        Filter by date:
                    </label>

                    <input
                        id="appointmentDate"
                        type="date"
                        style={styles.input}
                        value={selectedDate}
                        onChange={(event) =>
                            setSelectedDate(event.target.value)
                        }
                    />

                    <button
                        style={styles.button}
                        onClick={() => loadAppointments(selectedDate)}
                    >
                        Apply Filter
                    </button>

                    <button
                        style={{ ...styles.button, background: '#475569' }}
                        onClick={() => {
                            setSelectedDate('')
                            loadAppointments()
                        }}
                    >
                        Show All
                    </button>

                    <button
                        style={{ ...styles.button, background: '#059669' }}
                        onClick={() => loadAppointments(selectedDate)}
                    >
                        Refresh
                    </button>
                </div>

                {loading ? (
                    <p>Loading appointments...</p>
                ) : appointments.length === 0 ? (
                    <p>No appointments found.</p>
                ) : (
                    <div style={{ overflowX: 'auto' }}>
                        <table style={styles.table}>
                            <thead>
                            <tr>
                                {[
                                    'Patient',
                                    'Phone',
                                    'Date',
                                    'Time',
                                    'Department',
                                    'Status',
                                    'Token',
                                ].map((heading) => (
                                    <th key={heading} style={styles.cell}>
                                        {heading}
                                    </th>
                                ))}
                            </tr>
                            </thead>

                            <tbody>
                            {appointments.map((appointment) => (
                                <tr key={appointment.appointmentId}>
                                    <td style={styles.cell}>
                                        {appointment.patientName}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.patientPhone || '-'}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.appointmentDate}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.appointmentTime}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.departmentName}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.status}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.tokenNumber ?? '-'}
                                    </td>
                                </tr>
                            ))}
                            </tbody>
                        </table>
                    </div>
                )}
            </section>
        </main>
    )
}

export default DoctorDashboard
