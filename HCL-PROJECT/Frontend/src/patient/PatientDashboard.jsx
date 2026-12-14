
import { useEffect, useState } from 'react'
import { apiRequest, getErrorMessage } from '../services/api'

function PatientDashboard({ user, onLogout }) {
    const token = user?.token

    const [profile, setProfile] = useState(null)
    const [doctors, setDoctors] = useState([])
    const [appointments, setAppointments] = useState([])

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

            const [profileData, doctorData, appointmentData] =
                await Promise.all([
                    apiRequest('/patient-portal/profile', token),
                    apiRequest('/doctors', token),
                    apiRequest('/patient-portal/appointments', token),
                ])

            setProfile(profileData)
            setDoctors(Array.isArray(doctorData) ? doctorData : [])
            setAppointments(
                Array.isArray(appointmentData) ? appointmentData : [],
            )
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

            await apiRequest('/patient-portal/appointments', token, {
                method: 'POST',
                body: JSON.stringify({
                    doctorId: Number(doctorId),
                    appointmentDate,
                    appointmentTime: `${appointmentTime}:00`,
                }),
            })

            setMessage('Appointment booked successfully!')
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

    async function handleCancel(appointmentId) {
        const confirmed = window.confirm(
            'Are you sure you want to cancel this appointment?',
        )

        if (!confirmed) return

        try {
            setError('')
            setMessage('')

            await apiRequest(
                `/patient-portal/appointments/${appointmentId}/cancel`,
                token,
                { method: 'PATCH' },
            )

            setMessage('Appointment cancelled successfully!')
            await loadDashboard()
        } catch (err) {
            setError(getErrorMessage(err))
        }
    }

    const styles = {
        page: {
            minHeight: '100vh',
            background: '#f4f6fa',
            padding: '30px',
            fontFamily: 'Arial, sans-serif',
            color: '#263247',
        },
        header: {
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            flexWrap: 'wrap',
            gap: '15px',
            marginBottom: '25px',
        },
        card: {
            background: '#ffffff',
            padding: '22px',
            borderRadius: '12px',
            boxShadow: '0 2px 10px rgba(0,0,0,0.06)',
            marginBottom: '22px',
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
            padding: '11px 18px',
            background: '#2563eb',
            color: 'white',
            border: 'none',
            borderRadius: '7px',
            cursor: 'pointer',
        },
        cancelButton: {
            padding: '8px 13px',
            background: '#dc2626',
            color: 'white',
            border: 'none',
            borderRadius: '6px',
            cursor: 'pointer',
        },
    }

    if (loading) {
        return <div style={styles.page}>Loading patient dashboard...</div>
    }

    return (
        <div style={styles.page}>
            <header style={styles.header}>
                <div>
                    <h1>Hospital OPD</h1>
                    <p>Patient Dashboard</p>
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
                    color: '#b91c1c',
                    background: '#fee2e2',
                }}>
                    {error}
                </div>
            )}

            {message && (
                <div style={{
                    ...styles.card,
                    color: '#166534',
                    background: '#dcfce7',
                }}>
                    {message}
                </div>
            )}

            <section style={styles.card}>
                <h2>My Profile</h2>

                {profile && (
                    <div>
                        <p><strong>Name:</strong> {profile.fullName}</p>
                        <p><strong>Email:</strong> {profile.email}</p>
                        <p><strong>Medical ID:</strong> {profile.medicalId}</p>
                        <p><strong>Phone:</strong> {profile.phoneNumber || 'Not provided'}</p>
                    </div>
                )}
            </section>

            <section style={styles.card}>
                <h2>Book an Appointment</h2>

                <form onSubmit={handleBooking}>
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
                            style={styles.input}
                            min={today}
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
                <h2>My Appointments</h2>

                {appointments.length === 0 ? (
                    <p>You have no appointments yet.</p>
                ) : (
                    <div style={{ overflowX: 'auto' }}>
                        <table style={{
                            width: '100%',
                            borderCollapse: 'collapse',
                            textAlign: 'left',
                        }}>
                            <thead>
                            <tr>
                                <th style={{ padding: '12px' }}>Doctor</th>
                                <th style={{ padding: '12px' }}>Department</th>
                                <th style={{ padding: '12px' }}>Date</th>
                                <th style={{ padding: '12px' }}>Time</th>
                                <th style={{ padding: '12px' }}>Status</th>
                                <th style={{ padding: '12px' }}>Action</th>
                            </tr>
                            </thead>

                            <tbody>
                            {appointments.map((appointment) => (
                                <tr key={appointment.appointmentId}>
                                    <td style={{ padding: '12px' }}>
                                        {appointment.doctorName}
                                    </td>
                                    <td style={{ padding: '12px' }}>
                                        {appointment.departmentName}
                                    </td>
                                    <td style={{ padding: '12px' }}>
                                        {appointment.appointmentDate}
                                    </td>
                                    <td style={{ padding: '12px' }}>
                                        {appointment.appointmentTime}
                                    </td>
                                    <td style={{ padding: '12px' }}>
                                        {appointment.status}
                                    </td>
                                    <td style={{ padding: '12px' }}>
                                        {appointment.status !== 'CANCELLED'
                                            && appointment.status !== 'COMPLETED' && (
                                                <button
                                                    style={styles.cancelButton}
                                                    onClick={() => handleCancel(
                                                        appointment.appointmentId
                                                    )}
                                                >
                                                    Cancel
                                                </button>
                                            )}
                                    </td>
                                </tr>
                            ))}
                            </tbody>
                        </table>
                    </div>
                )}
            </section>
        </div>
    )
}

export default PatientDashboard
