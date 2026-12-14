
import { useEffect, useState } from 'react'
import { apiRequest, getErrorMessage } from '../services/api'

function ReceptionistDashboard({ user, onLogout }) {
    const token = user?.token

    const [patients, setPatients] = useState([])
    const [doctors, setDoctors] = useState([])
    const [appointments, setAppointments] = useState([])
    const [queue, setQueue] = useState([])

    const [patientId, setPatientId] = useState('')
    const [doctorId, setDoctorId] = useState('')
    const [appointmentDate, setAppointmentDate] = useState('')
    const [appointmentTime, setAppointmentTime] = useState('')

    const [loading, setLoading] = useState(true)
    const [booking, setBooking] = useState(false)
    const [message, setMessage] = useState('')
    const [error, setError] = useState('')

    const today = new Date().toLocaleDateString('en-CA')

    async function loadDashboard() {
        try {
            setLoading(true)
            setError('')

            const [
                patientData,
                doctorData,
                appointmentData,
                queueData,
            ] = await Promise.all([
                apiRequest('/patients', token),
                apiRequest('/doctors', token),
                apiRequest('/appointments', token),
                apiRequest('/opd/queue', token),
            ])

            setPatients(Array.isArray(patientData) ? patientData : [])
            setDoctors(Array.isArray(doctorData) ? doctorData : [])
            setAppointments(
                Array.isArray(appointmentData) ? appointmentData : [],
            )
            setQueue(Array.isArray(queueData) ? queueData : [])
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setLoading(false)
        }
    }

    useEffect(() => {
        loadDashboard()
    }, [])

    async function handleBooking(event) {
        event.preventDefault()

        try {
            setBooking(true)
            setError('')
            setMessage('')

            await apiRequest('/appointments', token, {
                method: 'POST',
                body: JSON.stringify({
                    patient: { id: Number(patientId) },
                    doctor: { id: Number(doctorId) },
                    appointmentDate,
                    appointmentTime: `${appointmentTime}:00`,
                }),
            })

            setMessage('Appointment booked successfully!')

            setPatientId('')
            setDoctorId('')
            setAppointmentDate('')
            setAppointmentTime('')

            await loadDashboard()
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setBooking(false)
        }
    }

    async function handleCheckIn(appointmentId) {
        try {
            setError('')
            setMessage('')

            await apiRequest(
                `/opd/check-in/${appointmentId}`,
                token,
                { method: 'POST' },
            )

            setMessage('Patient checked in successfully!')
            await loadDashboard()
        } catch (err) {
            setError(getErrorMessage(err))
        }
    }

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
        input: {
            width: '100%',
            padding: '11px',
            border: '1px solid #d5dce5',
            borderRadius: '7px',
            marginTop: '7px',
            boxSizing: 'border-box',
        },
        button: {
            padding: '10px 17px',
            background: '#2563eb',
            color: '#fff',
            border: 'none',
            borderRadius: '7px',
            cursor: 'pointer',
        },
        cell: {
            padding: '12px',
            borderBottom: '1px solid #e5e7eb',
            textAlign: 'left',
        },
    }

    function displayValue(value) {
        if (value === null || value === undefined) return '-'

        if (typeof value === 'object') {
            return JSON.stringify(value)
        }

        return String(value)
    }

    const queueColumns = [
        ...new Set(queue.flatMap((item) => Object.keys(item || {}))),
    ]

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
                    <p>Receptionist Dashboard</p>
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

            {message && (
                <div style={{
                    ...styles.card,
                    background: '#dcfce7',
                    color: '#166534',
                }}>
                    {message}
                </div>
            )}

            <section style={styles.card}>
                <h2>Book Appointment for Patient</h2>

                <form onSubmit={handleBooking}>
                    <div style={{ marginBottom: '15px' }}>
                        <label>Select Patient</label>
                        <select
                            style={styles.input}
                            value={patientId}
                            onChange={(e) => setPatientId(e.target.value)}
                            required
                        >
                            <option value="">Choose a patient</option>

                            {patients.map((patient) => (
                                <option key={patient.id} value={patient.id}>
                                    {patient.fullName} - {patient.medicalId}
                                </option>
                            ))}
                        </select>
                    </div>

                    <div style={{ marginBottom: '15px' }}>
                        <label>Select Doctor</label>
                        <select
                            style={styles.input}
                            value={doctorId}
                            onChange={(e) => setDoctorId(e.target.value)}
                            required
                        >
                            <option value="">Choose a doctor</option>

                            {doctors.map((doctor) => (
                                <option key={doctor.id} value={doctor.id}>
                                    {doctor.fullName} - {doctor.specialization}
                                </option>
                            ))}
                        </select>
                    </div>

                    <div style={{ marginBottom: '15px' }}>
                        <label>Appointment Date</label>
                        <input
                            type="date"
                            min={today}
                            style={styles.input}
                            value={appointmentDate}
                            onChange={(e) => setAppointmentDate(e.target.value)}
                            required
                        />
                    </div>

                    <div style={{ marginBottom: '15px' }}>
                        <label>Appointment Time</label>
                        <input
                            type="time"
                            style={styles.input}
                            value={appointmentTime}
                            onChange={(e) => setAppointmentTime(e.target.value)}
                            required
                        />
                    </div>

                    <button
                        type="submit"
                        style={styles.button}
                        disabled={booking}
                    >
                        {booking ? 'Booking...' : 'Book Appointment'}
                    </button>
                </form>
            </section>

            <section style={styles.card}>
                <div style={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'center',
                    flexWrap: 'wrap',
                }}>
                    <h2>All Appointments</h2>

                    <button
                        style={{ ...styles.button, background: '#059669' }}
                        onClick={loadDashboard}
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
                        <table style={{
                            width: '100%',
                            borderCollapse: 'collapse',
                        }}>
                            <thead>
                            <tr>
                                {[
                                    'Patient',
                                    'Doctor',
                                    'Date',
                                    'Time',
                                    'Status',
                                    'Action',
                                ].map((heading) => (
                                    <th key={heading} style={styles.cell}>
                                        {heading}
                                    </th>
                                ))}
                            </tr>
                            </thead>

                            <tbody>
                            {appointments.map((appointment) => (
                                <tr key={appointment.id}>
                                    <td style={styles.cell}>
                                        {appointment.patient?.fullName || '-'}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.doctor?.fullName || '-'}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.appointmentDate}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.appointmentTime}
                                    </td>
                                    <td style={styles.cell}>
                                        {appointment.status}
                                    </td>
                                    <td style={styles.cell}>
                                        {['BOOKED', 'CONFIRMED'].includes(
                                            appointment.status,
                                        ) ? (
                                            <button
                                                style={{
                                                    ...styles.button,
                                                    background: '#059669',
                                                }}
                                                onClick={() =>
                                                    handleCheckIn(appointment.id)
                                                }
                                            >
                                                Check In
                                            </button>
                                        ) : '-'}
                                    </td>
                                </tr>
                            ))}
                            </tbody>
                        </table>
                    </div>
                )}
            </section>

            <section style={styles.card}>
                <div style={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'center',
                    flexWrap: 'wrap',
                }}>
                    <h2>OPD Queue</h2>

                    <button
                        style={{ ...styles.button, background: '#059669' }}
                        onClick={loadDashboard}
                    >
                        Refresh Queue
                    </button>
                </div>

                {loading ? (
                    <p>Loading OPD queue...</p>
                ) : queue.length === 0 ? (
                    <p>No patients are currently in the OPD queue.</p>
                ) : (
                    <div style={{ overflowX: 'auto' }}>
                        <table style={{
                            width: '100%',
                            borderCollapse: 'collapse',
                        }}>
                            <thead>
                            <tr>
                                {queueColumns.map((column) => (
                                    <th key={column} style={styles.cell}>
                                        {column}
                                    </th>
                                ))}
                            </tr>
                            </thead>

                            <tbody>
                            {queue.map((item, index) => (
                                <tr key={item.id ?? item.appointmentId ?? index}>
                                    {queueColumns.map((column) => (
                                        <td key={column} style={styles.cell}>
                                            {displayValue(item[column])}
                                        </td>
                                    ))}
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

export default ReceptionistDashboard
