
import { useEffect, useState } from 'react'
import { apiRequest, getErrorMessage } from '../services/api'

function DoctorDashboard({ user, onLogout }) {
    const token = user?.token

    const [appointments, setAppointments] = useState([])
    const [selectedDate, setSelectedDate] = useState('')
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')
    const [message, setMessage] = useState('')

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

    function handleApplyFilter() {
        setMessage('')
        loadAppointments(selectedDate)
    }

    function handleShowAll() {
        setSelectedDate('')
        setMessage('')
        loadAppointments('')
    }

    async function handleRefresh() {
        setMessage('')
        await loadAppointments(selectedDate)
        setMessage('Appointments refreshed.')
    }

    function getStatusStyle(status) {
        const common = {
            display: 'inline-flex',
            alignItems: 'center',
            padding: '5px 11px',
            borderRadius: '30px',
            fontSize: '12px',
            fontWeight: '600',
            whiteSpace: 'nowrap',
        }

        switch (status) {
            case 'BOOKED':
            case 'CONFIRMED':
                return {
                    ...common,
                    background: '#DCFCE7',
                    color: '#14532D',
                }

            case 'CHECKED_IN':
                return {
                    ...common,
                    background: '#DBEAFE',
                    color: '#1E40AF',
                }

            case 'IN_CONSULTATION':
                return {
                    ...common,
                    background: '#FFDBCA',
                    color: '#7C2D12',
                }

            case 'COMPLETED':
                return {
                    ...common,
                    background: '#EDEEEB',
                    color: '#404945',
                }

            case 'CANCELLED':
                return {
                    ...common,
                    background: '#FFDAD6',
                    color: '#690005',
                }

            default:
                return {
                    ...common,
                    background: '#EDEEEB',
                    color: '#404945',
                }
        }
    }

    const styles = {
        page: {
            minHeight: '100vh',
            background: '#F9FAF7',
            color: '#191C1B',
            fontFamily: "'Commissioner', Arial, sans-serif",
        },

        header: {
            background: '#FFFFFF',
            borderBottom: '1px solid #C0C8C3',
        },

        headerInner: {
            maxWidth: '1280px',
            margin: '0 auto',
            padding: '20px 24px',
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            flexWrap: 'wrap',
            gap: '16px',
        },

        brand: {
            display: 'flex',
            alignItems: 'center',
            gap: '14px',
        },

        brandIcon: {
            width: '42px',
            height: '42px',
            borderRadius: '8px',
            background: '#134235',
            color: '#FFFFFF',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            fontSize: '23px',
        },

        heading: {
            margin: 0,
            fontSize: '23px',
            fontWeight: '700',
            letterSpacing: '-0.4px',
        },

        subtitle: {
            margin: '5px 0 0',
            color: '#404945',
            fontSize: '13px',
        },

        logoutButton: {
            display: 'flex',
            alignItems: 'center',
            gap: '8px',
            padding: '10px 17px',
            background: '#FFFFFF',
            color: '#191C1B',
            border: '1px solid #C0C8C3',
            borderRadius: '6px',
            fontSize: '14px',
            fontWeight: '600',
            cursor: 'pointer',
        },

        main: {
            width: '100%',
            maxWidth: '1280px',
            margin: '0 auto',
            padding: '28px 24px',
            boxSizing: 'border-box',
        },

        card: {
            background: '#FFFFFF',
            border: '1px solid #C0C8C3',
            borderRadius: '9px',
            padding: '24px',
            display: 'flex',
            flexDirection: 'column',
            gap: '22px',
        },

        cardHeader: {
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            flexWrap: 'wrap',
            gap: '12px',
            paddingBottom: '17px',
            borderBottom: '1px solid #C0C8C3',
        },

        sectionTitle: {
            margin: 0,
            fontSize: '21px',
            fontWeight: '600',
            display: 'flex',
            alignItems: 'center',
            gap: '10px',
        },

        countBadge: {
            minWidth: '28px',
            height: '28px',
            padding: '0 9px',
            borderRadius: '30px',
            background: '#EDEEEB',
            color: '#404945',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            fontSize: '13px',
            fontWeight: '600',
        },

        toolbar: {
            background: '#F3F4F1',
            border: '1px solid #C0C8C3',
            borderRadius: '8px',
            padding: '15px',
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            flexWrap: 'wrap',
            gap: '14px',
        },

        filterGroup: {
            display: 'flex',
            alignItems: 'center',
            flexWrap: 'wrap',
            gap: '10px',
        },

        label: {
            fontSize: '14px',
            fontWeight: '500',
        },

        dateInput: {
            padding: '10px 12px',
            background: '#FFFFFF',
            border: '1px solid #C0C8C3',
            borderRadius: '6px',
            fontSize: '13px',
            color: '#191C1B',
            fontFamily: 'monospace',
            outlineColor: '#134235',
        },

        primaryButton: {
            padding: '10px 16px',
            background: '#134235',
            color: '#FFFFFF',
            border: '1px solid #134235',
            borderRadius: '6px',
            fontSize: '13px',
            fontWeight: '600',
            cursor: 'pointer',
        },

        secondaryButton: {
            padding: '10px 16px',
            background: '#FFFFFF',
            color: '#191C1B',
            border: '1px solid #C0C8C3',
            borderRadius: '6px',
            fontSize: '13px',
            fontWeight: '600',
            cursor: 'pointer',
        },

        refreshButton: {
            padding: '10px 16px',
            background: '#FFFFFF',
            color: '#134235',
            border: '1px solid #134235',
            borderRadius: '6px',
            fontSize: '13px',
            fontWeight: '600',
            cursor: 'pointer',
        },

        tableWrapper: {
            width: '100%',
            overflowX: 'auto',
            border: '1px solid #C0C8C3',
            borderRadius: '7px',
        },

        table: {
            width: '100%',
            minWidth: '850px',
            borderCollapse: 'collapse',
            textAlign: 'left',
        },

        tableHead: {
            background: '#F3F4F1',
            borderBottom: '1px solid #C0C8C3',
        },

        th: {
            padding: '15px 16px',
            color: '#404945',
            fontSize: '11px',
            fontWeight: '600',
            textTransform: 'uppercase',
            letterSpacing: '0.7px',
            whiteSpace: 'nowrap',
        },

        td: {
            padding: '16px',
            borderBottom: '1px solid #E7E8E6',
            fontSize: '13px',
            color: '#404945',
            whiteSpace: 'nowrap',
        },

        patientName: {
            color: '#191C1B',
            fontWeight: '600',
        },

        mono: {
            fontFamily: 'monospace',
            fontSize: '13px',
            color: '#404945',
        },

        token: {
            fontFamily: 'monospace',
            fontWeight: '600',
            color: '#134235',
            textAlign: 'right',
        },

        feedback: {
            padding: '14px 16px',
            borderRadius: '7px',
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            gap: '12px',
            fontSize: '14px',
            fontWeight: '500',
        },

        emptyState: {
            padding: '45px 15px',
            textAlign: 'center',
            color: '#717975',
            fontSize: '14px',
        },
    }

    return (
        <div style={styles.page}>

            {/* Header */}
            <header style={styles.header}>
                <div style={styles.headerInner}>

                    <div style={styles.brand}>
                        <div style={styles.brandIcon}>
                            ✚
                        </div>

                        <div>
                            <h1 style={styles.heading}>
                                Hospital OPD
                            </h1>

                            <p style={styles.subtitle}>
                                Doctor Dashboard
                                <span style={{ margin: '0 9px' }}>•</span>
                                Signed in as {user?.email || 'Doctor'}
                            </p>
                        </div>
                    </div>

                    <button
                        type="button"
                        style={styles.logoutButton}
                        onClick={onLogout}
                    >
                        <span>↪</span>
                        Logout
                    </button>

                </div>
            </header>

            {/* Main Content */}
            <main style={styles.main}>

                {/* Success Notification */}
                {message && (
                    <div
                        role="status"
                        style={{
                            ...styles.feedback,
                            background: '#DCFCE7',
                            color: '#14532D',
                            border: '1px solid #86C99A',
                            marginBottom: '20px',
                        }}
                    >
                        <span>✓ &nbsp; {message}</span>

                        <button
                            type="button"
                            onClick={() => setMessage('')}
                            style={{
                                border: 'none',
                                background: 'transparent',
                                color: 'inherit',
                                cursor: 'pointer',
                                fontSize: '20px',
                            }}
                        >
                            ×
                        </button>
                    </div>
                )}

                {/* Error Notification */}
                {error && (
                    <div
                        role="alert"
                        style={{
                            ...styles.feedback,
                            background: '#FFDAD6',
                            color: '#690005',
                            border: '1px solid #E9A5A0',
                            marginBottom: '20px',
                        }}
                    >
                        <span>⚠ &nbsp; {error}</span>

                        <button
                            type="button"
                            onClick={() => setError('')}
                            style={{
                                border: 'none',
                                background: 'transparent',
                                color: 'inherit',
                                cursor: 'pointer',
                                fontSize: '20px',
                            }}
                        >
                            ×
                        </button>
                    </div>
                )}

                {/* Appointments Card */}
                <section style={styles.card}>

                    {/* Section Heading */}
                    <div style={styles.cardHeader}>
                        <h2 style={styles.sectionTitle}>
                            <span style={{ color: '#134235' }}>
                                ♧
                            </span>
                            My Appointments
                        </h2>

                        <span style={styles.countBadge}>
                            {appointments.length}
                        </span>
                    </div>

                    {/* Filter Toolbar */}
                    <div style={styles.toolbar}>

                        <div style={styles.filterGroup}>
                            <label
                                htmlFor="appointmentDate"
                                style={styles.label}
                            >
                                Filter by date:
                            </label>

                            <input
                                id="appointmentDate"
                                type="date"
                                style={styles.dateInput}
                                value={selectedDate}
                                onChange={(event) =>
                                    setSelectedDate(event.target.value)
                                }
                            />

                            <button
                                type="button"
                                style={styles.primaryButton}
                                onClick={handleApplyFilter}
                                disabled={loading}
                            >
                                Apply Filter
                            </button>

                            <button
                                type="button"
                                style={styles.secondaryButton}
                                onClick={handleShowAll}
                                disabled={loading}
                            >
                                Show All
                            </button>
                        </div>

                        <button
                            type="button"
                            style={{
                                ...styles.refreshButton,
                                opacity: loading ? 0.6 : 1,
                            }}
                            onClick={handleRefresh}
                            disabled={loading}
                        >
                            ↻ &nbsp; Refresh
                        </button>

                    </div>

                    {/* Appointments Table */}
                    <div style={styles.tableWrapper}>

                        {loading ? (
                            <div style={styles.emptyState}>
                                Loading appointments...
                            </div>
                        ) : appointments.length === 0 ? (
                            <div style={styles.emptyState}>
                                <div style={{
                                    fontSize: '30px',
                                    marginBottom: '10px',
                                }}>
                                    ▤
                                </div>

                                <strong>No appointments found.</strong>

                                <p>
                                    There are no appointments for the
                                    selected date.
                                </p>
                            </div>
                        ) : (
                            <table style={styles.table}>

                                <thead style={styles.tableHead}>
                                <tr>
                                    <th style={styles.th}>
                                        Patient
                                    </th>

                                    <th style={styles.th}>
                                        Phone
                                    </th>

                                    <th style={styles.th}>
                                        Date
                                    </th>

                                    <th style={styles.th}>
                                        Time
                                    </th>

                                    <th style={styles.th}>
                                        Department
                                    </th>

                                    <th style={styles.th}>
                                        Status
                                    </th>

                                    <th style={{
                                        ...styles.th,
                                        textAlign: 'right',
                                    }}>
                                        Token
                                    </th>
                                </tr>
                                </thead>

                                <tbody>
                                {appointments.map((appointment) => (
                                    <tr
                                        key={appointment.appointmentId}
                                        onMouseEnter={(event) => {
                                            event.currentTarget.style.background =
                                                '#F3F4F1'
                                        }}
                                        onMouseLeave={(event) => {
                                            event.currentTarget.style.background =
                                                '#FFFFFF'
                                        }}
                                    >
                                        <td style={{
                                            ...styles.td,
                                            ...styles.patientName,
                                        }}>
                                            {appointment.patientName || '-'}
                                        </td>

                                        <td style={{
                                            ...styles.td,
                                            ...styles.mono,
                                        }}>
                                            {appointment.patientPhone || '-'}
                                        </td>

                                        <td style={{
                                            ...styles.td,
                                            ...styles.mono,
                                        }}>
                                            {appointment.appointmentDate || '-'}
                                        </td>

                                        <td style={{
                                            ...styles.td,
                                            ...styles.mono,
                                        }}>
                                            {appointment.appointmentTime || '-'}
                                        </td>

                                        <td style={styles.td}>
                                            {appointment.departmentName || '-'}
                                        </td>

                                        <td style={styles.td}>
                                                <span style={getStatusStyle(
                                                    appointment.status
                                                )}>
                                                    {appointment.status || '-'}
                                                </span>
                                        </td>

                                        <td style={{
                                            ...styles.td,
                                            ...styles.token,
                                        }}>
                                            {appointment.tokenNumber != null
                                                ? `#${String(
                                                    appointment.tokenNumber
                                                ).padStart(2, '0')}`
                                                : '-'}
                                        </td>
                                    </tr>
                                ))}
                                </tbody>

                            </table>
                        )}

                    </div>

                </section>

            </main>
        </div>
    )
}

export default DoctorDashboard
