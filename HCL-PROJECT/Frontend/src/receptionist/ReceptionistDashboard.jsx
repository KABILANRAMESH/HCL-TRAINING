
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
    const [checkingIn, setCheckingIn] = useState(null)
    const [message, setMessage] = useState('')
    const [error, setError] = useState('')

    const today = new Date().toLocaleDateString('en-CA')

    const styles = {
        page: {
            minHeight: '100vh',
            padding: '30px',
            background: '#F9FAF7',
            color: '#263B32',
            fontFamily: 'Arial, sans-serif',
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
            background: '#FFFFFF',
            padding: '22px',
            borderRadius: '12px',
            border: '1px solid #E0E6E1',
            boxShadow: '0 2px 8px rgba(19,66,53,0.04)',
            minWidth: 0,
        },
        input: {
            width: '100%',
            padding: '11px',
            border: '1px solid #C0C8C3',
            borderRadius: '7px',
            marginTop: '7px',
            boxSizing: 'border-box',
            background: '#FFFFFF',
            color: '#263B32',
            fontSize: '14px',
        },
        label: {
            fontSize: '13px',
            fontWeight: '600',
            color: '#46584E',
        },
        button: {
            padding: '10px 17px',
            background: '#134235',
            color: '#FFFFFF',
            border: 'none',
            borderRadius: '7px',
            cursor: 'pointer',
            fontWeight: '600',
            fontSize: '13px',
        },
        secondaryButton: {
            padding: '9px 14px',
            background: '#EAF2ED',
            color: '#134235',
            border: '1px solid #D5E2D9',
            borderRadius: '7px',
            cursor: 'pointer',
            fontWeight: '600',
            fontSize: '12px',
        },
        cell: {
            padding: '13px 12px',
            borderBottom: '1px solid #E9EEEA',
            textAlign: 'left',
            fontSize: '13px',
            whiteSpace: 'nowrap',
        },
        heading: {
            color: '#134235',
            fontSize: '18px',
            margin: '0',
        },
    }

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
            setCheckingIn(appointmentId)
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
        } finally {
            setCheckingIn(null)
        }
    }

    function displayValue(value) {
        if (value === null || value === undefined) return '-'

        if (typeof value === 'object') {
            return JSON.stringify(value)
        }

        return String(value)
    }

    function statusStyle(status) {
        const colors = {
            BOOKED: { background: '#FFF4D6', color: '#946200' },
            CONFIRMED: { background: '#E5F0FF', color: '#245B9B' },
            CHECKED_IN: { background: '#DDF4E6', color: '#176B3A' },
            IN_CONSULTATION: { background: '#EDE7FF', color: '#6741A5' },
            COMPLETED: { background: '#E5F3EA', color: '#286343' },
            CANCELLED: { background: '#FDE8E7', color: '#B42318' },
        }

        return {
            display: 'inline-block',
            padding: '5px 9px',
            borderRadius: '20px',
            fontSize: '11px',
            fontWeight: '700',
            ...colors[status] || { background: '#EEF1EF', color: '#46584E' },
        }
    }

    const queueColumns = [
        { key: 'tokenNumber', label: 'Token' },
        { key: 'patientName', label: 'Patient' },
        { key: 'doctorName', label: 'Doctor' },
        { key: 'department', label: 'Department' },
        { key: 'status', label: 'Status' },
        { key: 'checkInTime', label: 'Check-in Time' },
    ]

    return (
        <main style={styles.page}>
            <header style={styles.header}>
                <div>
                    <h1 style={{
                        margin: '0 0 5px',
                        color: '#134235',
                        fontSize: '27px',
                    }}>
                        Hospital OPD
                    </h1>

                    <p style={{
                        margin: '0 0 7px',
                        color: '#607268',
                        fontSize: '14px',
                    }}>
                        Receptionist Dashboard
                    </p>

                    <p style={{
                        margin: 0,
                        color: '#78877F',
                        fontSize: '12px',
                    }}>
                        Signed in as {user?.email}
                    </p>
                </div>

                <button
                    style={{
                        ...styles.button,
                        background: '#B42318',
                    }}
                    onClick={onLogout}
                >
                    Logout
                </button>
            </header>

            {(error || message) && (
                <div style={{
                    padding: '13px 16px',
                    marginBottom: '20px',
                    borderRadius: '9px',
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'center',
                    gap: '12px',
                    background: error ? '#FDE8E7' : '#E5F3EA',
                    color: error ? '#B42318' : '#176B3A',
                    border: `1px solid ${error ? '#F5C4C1' : '#C6E6D0'}`,
                    fontSize: '13px',
                }}>
                    <span>{error || message}</span>

                    <button
                        onClick={() => {
                            setError('')
                            setMessage('')
                        }}
                        style={{
                            border: 'none',
                            background: 'transparent',
                            color: 'inherit',
                            cursor: 'pointer',
                            fontSize: '18px',
                        }}
                    >
                        ×
                    </button>
                </div>
            )}

            <div style={{
                display: 'grid',
                gridTemplateColumns: 'repeat(auto-fit, minmax(min(100%, 330px), 1fr))',
                gap: '20px',
                alignItems: 'start',
                marginBottom: '22px',
            }}>
                <section style={styles.card}>
                    <h2 style={{
                        ...styles.heading,
                        marginBottom: '20px',
                    }}>
                        Book Appointment
                    </h2>

                    <p style={{
                        margin: '-10px 0 20px',
                        color: '#78877F',
                        fontSize: '12px',
                    }}>
                        Create an appointment for a patient.
                    </p>

                    <form onSubmit={handleBooking}>
                        <div style={{ marginBottom: '17px' }}>
                            <label style={styles.label}>
                                Select Patient
                            </label>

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

                        <div style={{ marginBottom: '17px' }}>
                            <label style={styles.label}>
                                Select Doctor
                            </label>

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

                        <div style={{ marginBottom: '17px' }}>
                            <label style={styles.label}>
                                Appointment Date
                            </label>

                            <input
                                type="date"
                                min={today}
                                style={styles.input}
                                value={appointmentDate}
                                onChange={(e) => setAppointmentDate(e.target.value)}
                                required
                            />
                        </div>

                        <div style={{ marginBottom: '20px' }}>
                            <label style={styles.label}>
                                Appointment Time
                            </label>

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
                            style={{
                                ...styles.button,
                                width: '100%',
                                opacity: booking ? 0.7 : 1,
                            }}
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
                        gap: '12px',
                        marginBottom: '18px',
                    }}>
                        <div>
                            <h2 style={styles.heading}>
                                All Appointments
                            </h2>

                            <p style={{
                                color: '#78877F',
                                fontSize: '12px',
                                margin: '6px 0 0',
                            }}>
                                {appointments.length} appointments
                            </p>
                        </div>

                        <button
                            style={styles.secondaryButton}
                            onClick={loadDashboard}
                            disabled={loading}
                        >
                            {loading ? 'Refreshing...' : '↻ Refresh'}
                        </button>
                    </div>

                    {loading ? (
                        <p style={{ color: '#78877F', fontSize: '13px' }}>
                            Loading appointments...
                        </p>
                    ) : appointments.length === 0 ? (
                        <p style={{ color: '#78877F', fontSize: '13px' }}>
                            No appointments found.
                        </p>
                    ) : (
                        <div style={{ overflowX: 'auto' }}>
                            <table style={{
                                width: '100%',
                                borderCollapse: 'collapse',
                            }}>
                                <thead>
                                <tr style={{ background: '#F3F7F3' }}>
                                    {[
                                        'Patient',
                                        'Doctor',
                                        'Date',
                                        'Time',
                                        'Status',
                                        'Action',
                                    ].map((heading) => (
                                        <th
                                            key={heading}
                                            style={{
                                                ...styles.cell,
                                                color: '#52665A',
                                                fontSize: '11px',
                                            }}
                                        >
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
                                            {appointment.appointmentDate || '-'}
                                        </td>

                                        <td style={styles.cell}>
                                            {appointment.appointmentTime || '-'}
                                        </td>

                                        <td style={styles.cell}>
                                                <span style={statusStyle(appointment.status)}>
                                                    {appointment.status}
                                                </span>
                                        </td>

                                        <td style={styles.cell}>
                                            {['BOOKED', 'CONFIRMED'].includes(
                                                appointment.status,
                                            ) ? (
                                                <button
                                                    style={{
                                                        ...styles.button,
                                                        padding: '7px 11px',
                                                        fontSize: '11px',
                                                        opacity: checkingIn === appointment.id ? 0.7 : 1,
                                                    }}
                                                    disabled={checkingIn !== null}
                                                    onClick={() => handleCheckIn(appointment.id)}
                                                >
                                                    {checkingIn === appointment.id
                                                        ? 'Checking...'
                                                        : 'Check In'}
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
            </div>

            <section style={styles.card}>
                <div style={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'center',
                    flexWrap: 'wrap',
                    gap: '12px',
                    marginBottom: '18px',
                }}>
                    <div>
                        <h2 style={styles.heading}>
                            OPD Queue
                        </h2>

                        <p style={{
                            color: '#78877F',
                            fontSize: '12px',
                            margin: '6px 0 0',
                        }}>
                            {queue.length} patients in queue
                        </p>
                    </div>

                    <button
                        style={styles.secondaryButton}
                        onClick={loadDashboard}
                        disabled={loading}
                    >
                        {loading ? 'Refreshing...' : '↻ Refresh Queue'}
                    </button>
                </div>

                {loading ? (
                    <p style={{ color: '#78877F', fontSize: '13px' }}>
                        Loading OPD queue...
                    </p>
                ) : queue.length === 0 ? (
                    <p style={{ color: '#78877F', fontSize: '13px' }}>
                        No patients are currently in the OPD queue.
                    </p>
                ) : (
                    <div style={{ overflowX: 'auto' }}>
                        <table style={{
                            width: '100%',
                            borderCollapse: 'collapse',
                        }}>
                            <thead>
                            <tr style={{ background: '#F3F7F3' }}>
                                {queueColumns.map((column) => (
                                    <th
                                        key={column.key}
                                        style={{
                                            ...styles.cell,
                                            color: '#52665A',
                                            fontSize: '11px',
                                        }}
                                    >
                                        {column.label}
                                    </th>
                                ))}
                            </tr>
                            </thead>

                            <tbody>
                            {queue.map((item, index) => (
                                <tr key={item.id ?? item.appointmentId ?? index}>
                                    {queueColumns.map((column) => (
                                        <td key={column.key} style={styles.cell}>
                                            {column.key === 'status' && item[column.key] ? (
                                                <span style={statusStyle(item[column.key])}>
                                                        {displayValue(item[column.key])}
                                                    </span>
                                            ) : (
                                                displayValue(item[column.key])
                                            )}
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
