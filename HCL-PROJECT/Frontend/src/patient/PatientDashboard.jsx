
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
    const [cancellingId, setCancellingId] = useState(null)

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
                Array.isArray(appointmentData) ? appointmentData : []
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
            'Are you sure you want to cancel this appointment?'
        )

        if (!confirmed) return

        try {
            setCancellingId(appointmentId)
            setError('')
            setMessage('')

            await apiRequest(
                `/patient-portal/appointments/${appointmentId}/cancel`,
                token,
                { method: 'PATCH' }
            )

            setMessage('Appointment cancelled successfully!')
            await loadDashboard()
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setCancellingId(null)
        }
    }

    function getStatusStyle(status) {
        const styles = {
            BOOKED: {
                background: '#dcfce7',
                color: '#166534',
            },
            CONFIRMED: {
                background: '#dbeafe',
                color: '#1d4ed8',
            },
            CHECKED_IN: {
                background: '#fef3c7',
                color: '#92400e',
            },
            IN_CONSULTATION: {
                background: '#ede9fe',
                color: '#6d28d9',
            },
            COMPLETED: {
                background: '#e5e7eb',
                color: '#374151',
            },
            CANCELLED: {
                background: '#fee2e2',
                color: '#b91c1c',
            },
        }

        return styles[status] || {
            background: '#f3f4f6',
            color: '#374151',
        }
    }

    function formatDate(date) {
        if (!date) return '—'

        return new Date(`${date}T00:00:00`).toLocaleDateString(
            'en-IN',
            {
                day: '2-digit',
                month: 'short',
                year: 'numeric',
            }
        )
    }

    function formatTime(time) {
        if (!time) return '—'

        return time.slice(0, 5)
    }

    if (loading) {
        return (
            <div className="patient-loading">
                <div className="loading-spinner"></div>
                <p>Loading patient dashboard...</p>

                <style>{`
                    .patient-loading {
                        min-height: 100vh;
                        display: flex;
                        flex-direction: column;
                        align-items: center;
                        justify-content: center;
                        gap: 14px;
                        background: #f9faf7;
                        color: #134235;
                        font-family: 'DM Sans', sans-serif;
                    }

                    .loading-spinner {
                        width: 38px;
                        height: 38px;
                        border: 4px solid #dce9e3;
                        border-top-color: #134235;
                        border-radius: 50%;
                        animation: spin 0.8s linear infinite;
                    }

                    @keyframes spin {
                        to { transform: rotate(360deg); }
                    }
                `}</style>
            </div>
        )
    }

    return (
        <div className="patient-page">

            {/* Header */}
            <header className="patient-header">
                <div className="header-inner">
                    <div className="brand">
                        <div className="brand-icon">
                            <span className="material-symbols-outlined">
                                local_hospital
                            </span>
                        </div>

                        <div>
                            <h1>Hospital OPD</h1>
                            <p>Patient Dashboard</p>
                        </div>
                    </div>

                    <button
                        className="logout-button"
                        onClick={onLogout}
                    >
                        <span className="material-symbols-outlined">
                            logout
                        </span>
                        Logout
                    </button>
                </div>
            </header>

            {/* Main Content */}
            <main className="patient-main">

                {/* Feedback Messages */}
                {error && (
                    <div className="feedback error-feedback" role="alert">
                        <div>
                            <span className="material-symbols-outlined">
                                error
                            </span>
                            {error}
                        </div>

                        <button onClick={() => setError('')}>
                            <span className="material-symbols-outlined">
                                close
                            </span>
                        </button>
                    </div>
                )}

                {message && (
                    <div className="feedback success-feedback" role="status">
                        <div>
                            <span className="material-symbols-outlined">
                                check_circle
                            </span>
                            {message}
                        </div>

                        <button onClick={() => setMessage('')}>
                            <span className="material-symbols-outlined">
                                close
                            </span>
                        </button>
                    </div>
                )}

                {/* Profile Card */}
                <section className="profile-card">
                    <div className="section-heading profile-heading">
                        <div className="heading-title">
                            <span className="material-symbols-outlined">
                                badge
                            </span>
                            <h2>My Profile</h2>
                        </div>

                        <span className="medical-id">
                            ID: {profile?.medicalId || 'Not assigned'}
                        </span>
                    </div>

                    <div className="profile-grid">
                        <div className="profile-field">
                            <span>Name</span>
                            <strong>{profile?.fullName || '—'}</strong>
                        </div>

                        <div className="profile-field">
                            <span>Email</span>
                            <strong className="email-value">
                                {profile?.email || '—'}
                            </strong>
                        </div>

                        <div className="profile-field">
                            <span>Medical ID</span>
                            <strong className="mono-value">
                                {profile?.medicalId || '—'}
                            </strong>
                        </div>

                        <div className="profile-field">
                            <span>Phone</span>
                            <strong className="mono-value">
                                {profile?.phoneNumber || 'Not provided'}
                            </strong>
                        </div>
                    </div>
                </section>

                {/* Booking and Appointments */}
                <div className="workspace-grid">

                    {/* Book Appointment */}
                    <section className="content-card booking-card">
                        <div className="card-heading">
                            <div className="heading-title">
                                <span className="material-symbols-outlined">
                                    calendar_add_on
                                </span>
                                <h2>Book an Appointment</h2>
                            </div>

                            <p>
                                Select a specialist, date, and preferred
                                time slot.
                            </p>
                        </div>

                        <form
                            className="booking-form"
                            onSubmit={handleBooking}
                        >
                            <label>
                                Select Doctor

                                <select
                                    value={doctorId}
                                    onChange={(e) =>
                                        setDoctorId(e.target.value)
                                    }
                                    required
                                >
                                    <option value="">
                                        Choose a doctor
                                    </option>

                                    {doctors.map((doctor) => (
                                        <option
                                            key={doctor.id}
                                            value={doctor.id}
                                        >
                                            {doctor.fullName} - {doctor.specialization}
                                        </option>
                                    ))}
                                </select>
                            </label>

                            <label>
                                Appointment Date

                                <input
                                    type="date"
                                    min={today}
                                    value={appointmentDate}
                                    onChange={(e) =>
                                        setAppointmentDate(e.target.value)
                                    }
                                    required
                                />
                            </label>

                            <label>
                                Appointment Time

                                <input
                                    type="time"
                                    value={appointmentTime}
                                    onChange={(e) =>
                                        setAppointmentTime(e.target.value)
                                    }
                                    required
                                />
                            </label>

                            <button
                                type="submit"
                                className="book-button"
                                disabled={booking}
                            >
                                <span className="material-symbols-outlined">
                                    {booking ? 'hourglass_top' : 'event_available'}
                                </span>

                                {booking
                                    ? 'Booking...'
                                    : 'Book Appointment'}
                            </button>
                        </form>

                        <div className="booking-note">
                            <span className="material-symbols-outlined">
                                info
                            </span>
                            Please check your selected date and time before
                            booking.
                        </div>
                    </section>

                    {/* My Appointments */}
                    <section className="content-card appointments-card">
                        <div className="appointments-heading">
                            <div className="heading-title">
                                <span className="material-symbols-outlined">
                                    event_note
                                </span>
                                <h2>My Appointments</h2>
                            </div>

                            <span className="appointment-count">
                                {appointments.length}
                            </span>
                        </div>

                        {appointments.length === 0 ? (
                            <div className="empty-state">
                                <span className="material-symbols-outlined">
                                    event_busy
                                </span>

                                <h3>No appointments yet</h3>

                                <p>
                                    Book your first appointment using the
                                    form.
                                </p>
                            </div>
                        ) : (
                            <div className="table-wrapper">
                                <table className="appointments-table">
                                    <thead>
                                    <tr>
                                        <th>Doctor</th>
                                        <th>Department</th>
                                        <th>Date</th>
                                        <th>Time</th>
                                        <th>Status</th>
                                        <th className="action-column">
                                            Action
                                        </th>
                                    </tr>
                                    </thead>

                                    <tbody>
                                    {appointments.map((appointment) => (
                                        <tr
                                            key={appointment.appointmentId}
                                        >
                                            <td className="doctor-cell">
                                                {appointment.doctorName}
                                            </td>

                                            <td>
                                                {appointment.departmentName}
                                            </td>

                                            <td className="date-cell">
                                                {formatDate(
                                                    appointment.appointmentDate
                                                )}
                                            </td>

                                            <td className="date-cell">
                                                {formatTime(
                                                    appointment.appointmentTime
                                                )}
                                            </td>

                                            <td>
                                                    <span
                                                        className="status-badge"
                                                        style={getStatusStyle(
                                                            appointment.status
                                                        )}
                                                    >
                                                        {appointment.status?.replaceAll(
                                                            '_',
                                                            ' '
                                                        )}
                                                    </span>
                                            </td>

                                            <td className="action-column">
                                                {appointment.status !== 'CANCELLED' &&
                                                appointment.status !== 'COMPLETED' ? (
                                                    <button
                                                        className="cancel-button"
                                                        disabled={
                                                            cancellingId === appointment.appointmentId
                                                        }
                                                        onClick={() =>
                                                            handleCancel(
                                                                appointment.appointmentId
                                                            )
                                                        }
                                                    >
                                                        {cancellingId === appointment.appointmentId
                                                            ? 'Cancelling...'
                                                            : 'Cancel'}
                                                    </button>
                                                ) : (
                                                    <span className="no-action">
                                                                —
                                                            </span>
                                                )}
                                            </td>
                                        </tr>
                                    ))}
                                    </tbody>
                                </table>
                            </div>
                        )}

                        <div className="appointments-footer">
                            Showing {appointments.length} appointment
                            {appointments.length !== 1 ? 's' : ''}
                        </div>
                    </section>
                </div>

                {/* Footer */}
                <footer className="patient-footer">
                    <p>© {new Date().getFullYear()} Hospital OPD Management System</p>
                    <span>Patient Portal</span>
                </footer>
            </main>

            {/* Styling */}
            <style>{`
                @import url('https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700&family=Commissioner:wght@400;500;600&family=DM+Mono:wght@500&family=Material+Symbols+Outlined');

                * {
                    box-sizing: border-box;
                }

                .patient-page {
                    min-height: 100vh;
                    background: #f9faf7;
                    color: #191c1b;
                    font-family: 'Commissioner', sans-serif;
                }

                .patient-header {
                    background: #ffffff;
                    border-bottom: 1px solid #dce2dd;
                }

                .header-inner {
                    max-width: 1280px;
                    margin: 0 auto;
                    padding: 17px 28px;
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    gap: 16px;
                }

                .brand {
                    display: flex;
                    align-items: center;
                    gap: 13px;
                }

                .brand-icon {
                    width: 46px;
                    height: 46px;
                    border-radius: 9px;
                    background: #134235;
                    color: white;
                    display: flex;
                    align-items: center;
                    justify-content: center;
                }

                .brand-icon span {
                    font-size: 27px;
                }

                .brand h1 {
                    margin: 0;
                    font-family: 'DM Sans', sans-serif;
                    font-size: 22px;
                    font-weight: 700;
                    color: #191c1b;
                }

                .brand p {
                    margin: 3px 0 0;
                    font-size: 13px;
                    color: #66716b;
                }

                .logout-button {
                    display: inline-flex;
                    align-items: center;
                    justify-content: center;
                    gap: 8px;
                    padding: 10px 17px;
                    background: white;
                    color: #29332e;
                    border: 1px solid #c0c8c3;
                    border-radius: 7px;
                    font-family: inherit;
                    font-size: 14px;
                    font-weight: 600;
                    cursor: pointer;
                    transition: 0.2s ease;
                }

                .logout-button:hover {
                    background: #fee2e2;
                    border-color: #dc2626;
                    color: #991b1b;
                }

                .patient-main {
                    max-width: 1280px;
                    margin: 0 auto;
                    padding: 28px;
                }

                .feedback {
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                    gap: 12px;
                    padding: 13px 16px;
                    border-radius: 8px;
                    margin-bottom: 20px;
                    font-size: 14px;
                    font-weight: 500;
                }

                .feedback > div {
                    display: flex;
                    align-items: center;
                    gap: 10px;
                }

                .feedback button {
                    border: none;
                    background: transparent;
                    cursor: pointer;
                    display: flex;
                    align-items: center;
                    color: inherit;
                }

                .success-feedback {
                    background: #dcfce7;
                    color: #14532d;
                    border: 1px solid #86c99a;
                }

                .error-feedback {
                    background: #fee2e2;
                    color: #991b1b;
                    border: 1px solid #f5a4a4;
                }

                .profile-card,
                .content-card {
                    background: #ffffff;
                    border: 1px solid #dce2dd;
                    border-radius: 10px;
                    padding: 23px;
                }

                .profile-card {
                    margin-bottom: 24px;
                }

                .section-heading,
                .appointments-heading {
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    flex-wrap: wrap;
                    gap: 12px;
                }

                .profile-heading {
                    border-bottom: 1px solid #e0e5e1;
                    padding-bottom: 16px;
                    margin-bottom: 20px;
                }

                .heading-title {
                    display: flex;
                    align-items: center;
                    gap: 10px;
                    min-width: 0;
                }

                .heading-title > span {
                    color: #134235;
                    font-size: 23px;
                    flex-shrink: 0;
                }

                .heading-title h2 {
                    margin: 0;
                    font-family: 'DM Sans', sans-serif;
                    font-size: 20px;
                    font-weight: 600;
                    color: #191c1b;
                }

                .medical-id {
                    padding: 6px 12px;
                    border-radius: 20px;
                    background: #f0f3f0;
                    color: #45524b;
                    font-family: 'DM Mono', monospace;
                    font-size: 12px;
                }

                .profile-grid {
                    display: grid;
                    grid-template-columns: repeat(4, minmax(0, 1fr));
                    gap: 20px;
                }

                .profile-field {
                    display: flex;
                    flex-direction: column;
                    gap: 7px;
                    min-width: 0;
                }

                .profile-field > span {
                    color: #6a756e;
                    font-size: 12px;
                    font-weight: 600;
                    text-transform: uppercase;
                    letter-spacing: 0.4px;
                }

                .profile-field strong {
                    font-size: 15px;
                    font-weight: 500;
                    color: #252d28;
                    overflow-wrap: anywhere;
                }

                .profile-field .email-value {
                    font-size: 14px;
                }

                .mono-value {
                    font-family: 'DM Mono', monospace;
                    font-size: 13px !important;
                }

                .workspace-grid {
                    display: grid;
                    grid-template-columns: minmax(280px, 4fr) minmax(0, 8fr);
                    gap: 24px;
                    align-items: start;
                }

                .content-card {
                    min-width: 0;
                }

                .card-heading {
                    border-bottom: 1px solid #e0e5e1;
                    padding-bottom: 17px;
                    margin-bottom: 20px;
                }

                .card-heading p {
                    margin: 9px 0 0 33px;
                    color: #68736d;
                    font-size: 13px;
                    line-height: 1.6;
                }

                .booking-form {
                    display: flex;
                    flex-direction: column;
                    gap: 18px;
                }

                .booking-form label {
                    display: flex;
                    flex-direction: column;
                    gap: 8px;
                    color: #303a34;
                    font-size: 13px;
                    font-weight: 600;
                }

                .booking-form input,
                .booking-form select {
                    width: 100%;
                    min-height: 43px;
                    padding: 10px 12px;
                    border: 1px solid #c8d0ca;
                    border-radius: 6px;
                    background: #ffffff;
                    color: #202923;
                    font-family: inherit;
                    font-size: 14px;
                    outline: none;
                    transition: border-color 0.2s, box-shadow 0.2s;
                }

                .booking-form input:focus,
                .booking-form select:focus {
                    border-color: #134235;
                    box-shadow: 0 0 0 3px rgba(19, 66, 53, 0.10);
                }

                .book-button {
                    width: 100%;
                    min-height: 44px;
                    display: flex;
                    align-items: center;
                    justify-content: center;
                    gap: 9px;
                    padding: 11px 16px;
                    border: none;
                    border-radius: 6px;
                    background: #134235;
                    color: white;
                    font-family: inherit;
                    font-size: 14px;
                    font-weight: 600;
                    cursor: pointer;
                    transition: background 0.2s;
                }

                .book-button:hover {
                    background: #245a48;
                }

                .book-button:disabled {
                    opacity: 0.65;
                    cursor: not-allowed;
                }

                .booking-note {
                    display: flex;
                    align-items: flex-start;
                    gap: 8px;
                    margin-top: 20px;
                    padding: 12px;
                    background: #f3f6f3;
                    border-radius: 6px;
                    color: #627068;
                    font-size: 12px;
                    line-height: 1.5;
                }

                .booking-note span {
                    font-size: 17px;
                    color: #134235;
                    flex-shrink: 0;
                }

                .appointments-heading {
                    margin-bottom: 20px;
                }

                .appointment-count {
                    display: inline-flex;
                    align-items: center;
                    justify-content: center;
                    min-width: 28px;
                    height: 28px;
                    padding: 0 9px;
                    border-radius: 20px;
                    background: #e9eeea;
                    color: #27372e;
                    font-family: 'DM Mono', monospace;
                    font-size: 13px;
                }

                .table-wrapper {
                    width: 100%;
                    overflow-x: auto;
                    border: 1px solid #dce2dd;
                    border-radius: 7px;
                }

                .appointments-table {
                    width: 100%;
                    border-collapse: collapse;
                    text-align: left;
                    font-size: 13px;
                }

                .appointments-table th {
                    padding: 13px 12px;
                    background: #f2f5f2;
                    color: #59665e;
                    font-size: 11px;
                    font-weight: 600;
                    text-transform: uppercase;
                    letter-spacing: 0.5px;
                    white-space: nowrap;
                    border-bottom: 1px solid #dce2dd;
                }

                .appointments-table td {
                    padding: 15px 12px;
                    border-bottom: 1px solid #e7ebe8;
                    color: #536057;
                    white-space: nowrap;
                }

                .appointments-table tbody tr:last-child td {
                    border-bottom: none;
                }

                .appointments-table tbody tr:hover {
                    background: #f8faf8;
                }

                .appointments-table .doctor-cell {
                    color: #26342b;
                    font-weight: 600;
                }

                .appointments-table .date-cell {
                    font-family: 'DM Mono', monospace;
                    font-size: 12px;
                }

                .status-badge {
                    display: inline-flex;
                    align-items: center;
                    padding: 5px 9px;
                    border-radius: 20px;
                    font-size: 10px;
                    font-weight: 700;
                    letter-spacing: 0.3px;
                }

                .action-column {
                    text-align: right;
                }

                .cancel-button {
                    padding: 7px 12px;
                    border: none;
                    border-radius: 5px;
                    background: #fee2e2;
                    color: #991b1b;
                    font-family: inherit;
                    font-size: 12px;
                    font-weight: 600;
                    cursor: pointer;
                    transition: 0.2s;
                }

                .cancel-button:hover {
                    background: #dc2626;
                    color: white;
                }

                .cancel-button:disabled {
                    opacity: 0.6;
                    cursor: not-allowed;
                }

                .no-action {
                    color: #9ca3af;
                }

                .empty-state {
                    padding: 45px 15px;
                    text-align: center;
                    background: #fafbf9;
                    border: 1px dashed #cbd5ce;
                    border-radius: 8px;
                }

                .empty-state > span {
                    color: #8b9b90;
                    font-size: 38px;
                }

                .empty-state h3 {
                    margin: 12px 0 5px;
                    font-family: 'DM Sans', sans-serif;
                    font-size: 16px;
                    color: #26342b;
                }

                .empty-state p {
                    margin: 0;
                    color: #77827a;
                    font-size: 13px;
                }

                .appointments-footer {
                    margin-top: 15px;
                    color: #7b857e;
                    font-size: 12px;
                }

                .patient-footer {
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                    flex-wrap: wrap;
                    gap: 10px;
                    margin-top: 28px;
                    padding: 17px 2px;
                    border-top: 1px solid #dce2dd;
                    color: #78827b;
                    font-size: 12px;
                }

                .patient-footer p {
                    margin: 0;
                }

                .patient-footer span {
                    color: #134235;
                    font-weight: 600;
                }

                @media (max-width: 950px) {
                    .workspace-grid {
                        grid-template-columns: 1fr;
                    }

                    .profile-grid {
                        grid-template-columns: repeat(2, minmax(0, 1fr));
                    }
                }

                @media (max-width: 600px) {
                    .header-inner {
                        padding: 14px 16px;
                    }

                    .brand h1 {
                        font-size: 19px;
                    }

                    .patient-main {
                        padding: 18px 14px;
                    }

                    .profile-card,
                    .content-card {
                        padding: 17px;
                    }

                    .profile-grid {
                        grid-template-columns: 1fr;
                        gap: 17px;
                    }

                    .heading-title h2 {
                        font-size: 17px;
                    }

                    .medical-id {
                        font-size: 11px;
                    }

                    .logout-button {
                        padding: 9px 12px;
                        font-size: 12px;
                    }

                    .card-heading p {
                        margin-left: 0;
                    }

                    .patient-footer {
                        font-size: 11px;
                    }
                }
            `}</style>
        </div>
    )
}

export default PatientDashboard
