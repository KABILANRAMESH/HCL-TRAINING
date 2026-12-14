import { useEffect, useState } from 'react'
import { apiRequest, getErrorMessage } from '../services/api'

const NAV_ITEMS = [
  { id: 'overview', label: 'Overview', icon: '▦' },
  { id: 'patients', label: 'Patients', icon: '♙' },
  { id: 'doctors', label: 'Doctors', icon: '✚' },
  { id: 'departments', label: 'Departments', icon: '▤' },
  { id: 'appointments', label: 'Appointments', icon: '▣' },
  { id: 'bills', label: 'Billing', icon: '₹' },
  { id: 'reports', label: 'Reports', icon: '▥' },
  { id: 'staff', label: 'Staff accounts', icon: '♧' },
]

const EMPTY_FORMS = {
  patients: {
    fullName: '',
    dateOfBirth: '',
    gender: '',
    email: '',
    phoneNumber: '',
    address: '',
  },
  doctors: {
    fullName: '',
    email: '',
    phoneNumber: '',
    specialization: '',
    qualification: '',
    experienceYears: '',
    consultationFee: '',
    departmentId: '',
  },
  departments: {
    departmentName: '',
    description: '',
    location: '',
    contactNumber: '',
  },
}

function formatDate(value) {
  if (!value) return '—'

  const date = new Date(`${value}`.slice(0, 10) + 'T00:00:00')

  return Number.isNaN(date.getTime())
      ? value
      : date.toLocaleDateString()
}

function formatDateTime(value) {
  if (!value) return '—'

  const date = new Date(value)

  return Number.isNaN(date.getTime())
      ? value
      : date.toLocaleString()
}

function formatAmount(value) {
  const amount = Number(value)

  if (!Number.isFinite(amount)) return '—'

  return new Intl.NumberFormat('en-IN', {
    style: 'currency',
    currency: 'INR',
    maximumFractionDigits: 2,
  }).format(amount)
}

function getRoleName(role) {
  return `${role || ''}`.replace(/^ROLE_/, '').toUpperCase()
}

function AdminDashboard({ user, onLogout }) {
  const isAdmin = getRoleName(user?.role) === 'ADMIN'
  const [activeTab, setActiveTab] = useState('overview')
  const [pageLoading, setPageLoading] = useState(false)
  const [pageError, setPageError] = useState('')
  const [notice, setNotice] = useState('')
  const [data, setData] = useState({
    patients: [],
    doctors: [],
    departments: [],
    appointments: [],
    bills: [],
  })

  const [showForm, setShowForm] = useState(false)
  const [editingId, setEditingId] = useState(null)
  const [formData, setFormData] = useState({})
  const [saving, setSaving] = useState(false)

  const [reportDate, setReportDate] = useState(
      new Date().toISOString().slice(0, 10),
  )
  const [reports, setReports] = useState(null)
  const [reportLoading, setReportLoading] = useState(false)

  const [staffEmail, setStaffEmail] = useState('')
  const [staffPassword, setStaffPassword] = useState('')
  const [staffRole, setStaffRole] = useState('RECEPTIONIST')
  const [linkEmail, setLinkEmail] = useState('')
  const [linkDoctorId, setLinkDoctorId] = useState('')
  const [staffSaving, setStaffSaving] = useState(false)

  async function loadOverview() {
    setPageLoading(true)
    setPageError('')

    const endpoints = [
      ['patients', '/patients'],
      ['doctors', '/doctors'],
      ['departments', '/departments'],
      ['appointments', '/appointments'],
      ['bills', '/bills'],
    ]

    try {
      const results = await Promise.all(
          endpoints.map(async ([key, path]) => {
            const result = await apiRequest(path, user.token)
            return [key, Array.isArray(result) ? result : []]
          }),
      )

      setData((current) => ({
        ...current,
        ...Object.fromEntries(results),
      }))
    } catch (err) {
      setPageError(getErrorMessage(err))
    } finally {
      setPageLoading(false)
    }
  }

  async function loadSection(section) {
    if (section === 'overview') {
      await loadOverview()
      return
    }

    if (section === 'reports' || section === 'staff') {
      setPageError('')
      return
    }

    const endpointMap = {
      patients: '/patients',
      doctors: '/doctors',
      departments: '/departments',
      appointments: '/appointments',
      bills: '/bills',
    }

    const path = endpointMap[section]
    if (!path) return

    setPageLoading(true)
    setPageError('')

    try {
      const result = await apiRequest(path, user.token)

      setData((current) => ({
        ...current,
        [section]: Array.isArray(result) ? result : [],
      }))
    } catch (err) {
      setPageError(getErrorMessage(err))
    } finally {
      setPageLoading(false)
    }
  }

  useEffect(() => {
    if (user && isAdmin) {
      loadSection(activeTab)
    }
    // Loading is triggered when the selected dashboard section changes.
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [user, activeTab])

  function openCreateForm() {
    setEditingId(null)
    setFormData({ ...EMPTY_FORMS[activeTab] })
    setPageError('')
    setNotice('')
    setShowForm(true)
  }

  function openEditForm(item) {
    setEditingId(item.id)

    if (activeTab === 'patients') {
      setFormData({
        fullName: item.fullName || '',
        dateOfBirth: item.dateOfBirth || '',
        gender: item.gender || '',
        email: item.email || '',
        phoneNumber: item.phoneNumber || '',
        address: item.address || '',
      })
    } else if (activeTab === 'doctors') {
      setFormData({
        fullName: item.fullName || '',
        email: item.email || '',
        phoneNumber: item.phoneNumber || '',
        specialization: item.specialization || '',
        qualification: item.qualification || '',
        experienceYears: item.experienceYears ?? '',
        consultationFee: item.consultationFee ?? '',
        departmentId: item.department?.id ?? '',
      })
    } else if (activeTab === 'departments') {
      setFormData({
        departmentName: item.departmentName || '',
        description: item.description || '',
        location: item.location || '',
        contactNumber: item.contactNumber || '',
      })
    }

    setPageError('')
    setNotice('')
    setShowForm(true)
  }

  function closeForm() {
    setShowForm(false)
    setEditingId(null)
    setFormData({})
  }

  function updateFormField(event) {
    const { name, value } = event.target

    setFormData((current) => ({
      ...current,
      [name]: value,
    }))
  }

  function buildEntityPayload() {
    if (activeTab === 'patients') {
      return {
        fullName: formData.fullName.trim(),
        dateOfBirth: formData.dateOfBirth || null,
        gender: formData.gender,
        email: formData.email.trim(),
        phoneNumber: formData.phoneNumber.trim(),
        address: formData.address.trim(),
      }
    }

    if (activeTab === 'doctors') {
      return {
        fullName: formData.fullName.trim(),
        email: formData.email.trim(),
        phoneNumber: formData.phoneNumber.trim(),
        specialization: formData.specialization.trim(),
        qualification: formData.qualification.trim(),
        experienceYears: Number(formData.experienceYears),
        consultationFee: Number(formData.consultationFee),
        department: {
          id: Number(formData.departmentId),
        },
      }
    }

    return {
      departmentName: formData.departmentName.trim(),
      description: formData.description.trim(),
      location: formData.location.trim(),
      contactNumber: formData.contactNumber.trim(),
    }
  }

  async function saveEntity(event) {
    event.preventDefault()
    setSaving(true)
    setPageError('')
    setNotice('')

    const collection = activeTab
    const endpointMap = {
      patients: '/patients',
      doctors: '/doctors',
      departments: '/departments',
    }

    const basePath = endpointMap[collection]
    const isEditing = editingId !== null

    try {
      await apiRequest(
          isEditing ? `${basePath}/${editingId}` : basePath,
          user.token,
          {
            method: isEditing ? 'PUT' : 'POST',
            body: JSON.stringify(buildEntityPayload()),
          },
      )

      closeForm()
      setNotice(
          `${collection.slice(0, -1)} ${isEditing ? 'updated' : 'created'} successfully.`,
      )
      await loadSection(collection)
    } catch (err) {
      setPageError(getErrorMessage(err))
    } finally {
      setSaving(false)
    }
  }

  async function deleteEntity(collection, id) {
    const confirmed = window.confirm(
        `Are you sure you want to delete this ${collection.slice(0, -1)}?`,
    )

    if (!confirmed) return

    setPageError('')
    setNotice('')

    const endpointMap = {
      patients: '/patients',
      doctors: '/doctors',
      departments: '/departments',
    }

    try {
      await apiRequest(`${endpointMap[collection]}/${id}`, user.token, {
        method: 'DELETE',
      })

      setNotice('Record deleted successfully.')
      await loadSection(collection)
    } catch (err) {
      setPageError(getErrorMessage(err))
    }
  }

  async function cancelAppointment(id) {
    if (!window.confirm('Cancel this appointment?')) return

    setPageError('')
    setNotice('')

    try {
      await apiRequest(`/appointments/${id}/cancel`, user.token, {
        method: 'PATCH',
      })

      setNotice('Appointment cancelled successfully.')
      await loadSection('appointments')
    } catch (err) {
      setPageError(getErrorMessage(err))
    }
  }

  async function updateBillPayment(bill, paymentStatus, paymentMethod) {
    setPageError('')
    setNotice('')

    const query = new URLSearchParams({ paymentStatus })

    if (paymentMethod) {
      query.set('paymentMethod', paymentMethod)
    }

    try {
      await apiRequest(
          `/bills/${bill.id}/payment?${query.toString()}`,
          user.token,
          { method: 'PATCH' },
      )

      setNotice('Payment information updated.')
      await loadSection('bills')
    } catch (err) {
      setPageError(getErrorMessage(err))
    }
  }

  async function loadReports(event) {
    event.preventDefault()
    setReportLoading(true)
    setPageError('')
    setReports(null)

    try {
      const dateQuery = `?date=${encodeURIComponent(reportDate)}`

      const [footfall, departmentLoad, doctorLoad] = await Promise.all([
        apiRequest(`/reports/footfall${dateQuery}`, user.token),
        apiRequest(`/reports/department-load${dateQuery}`, user.token),
        apiRequest(`/reports/doctor-load${dateQuery}`, user.token),
      ])

      setReports({
        footfall,
        departmentLoad,
        doctorLoad,
      })
    } catch (err) {
      setPageError(getErrorMessage(err))
    } finally {
      setReportLoading(false)
    }
  }

  async function createStaff(event) {
    event.preventDefault()
    setStaffSaving(true)
    setPageError('')
    setNotice('')

    try {
      await apiRequest('/staff', user.token, {
        method: 'POST',
        body: JSON.stringify({
          email: staffEmail.trim(),
          password: staffPassword,
          role: staffRole,
        }),
      })

      setStaffEmail('')
      setStaffPassword('')
      setStaffRole('RECEPTIONIST')
      setNotice('Staff account created successfully.')
    } catch (err) {
      setPageError(getErrorMessage(err))
    } finally {
      setStaffSaving(false)
    }
  }

  async function linkDoctorAccount(event) {
    event.preventDefault()
    setStaffSaving(true)
    setPageError('')
    setNotice('')

    try {
      await apiRequest('/staff/link-doctor', user.token, {
        method: 'POST',
        body: JSON.stringify({
          email: linkEmail.trim(),
          doctorId: Number(linkDoctorId),
        }),
      })

      setLinkEmail('')
      setLinkDoctorId('')
      setNotice('Doctor account linked successfully.')
    } catch (err) {
      setPageError(getErrorMessage(err))
    } finally {
      setStaffSaving(false)
    }
  }

  function renderEntityForm() {
    if (!showForm) return null

    const title = editingId ? 'Edit record' : 'Add new record'

    return (
        <div className="modal-backdrop" onMouseDown={closeForm}>
          <section
              className="form-modal"
              role="dialog"
              aria-modal="true"
              aria-labelledby="entity-form-title"
              onMouseDown={(event) => event.stopPropagation()}
          >
            <div className="modal-heading">
              <div>
                <span className="eyebrow">RECORD MANAGEMENT</span>
                <h2 id="entity-form-title">{title}</h2>
              </div>
              <button
                  className="icon-button"
                  type="button"
                  onClick={closeForm}
                  aria-label="Close form"
              >
                ×
              </button>
            </div>

            <form onSubmit={saveEntity}>
              {activeTab === 'patients' && (
                  <>
                    <FormField label="Full name" name="fullName" value={formData.fullName} onChange={updateFormField} required />
                    <FormField label="Date of birth" name="dateOfBirth" type="date" value={formData.dateOfBirth} onChange={updateFormField} />
                    <FormField label="Gender" name="gender" value={formData.gender} onChange={updateFormField} placeholder="Male / Female / Other" />
                    <FormField label="Email address" name="email" type="email" value={formData.email} onChange={updateFormField} required />
                    <FormField label="Phone number" name="phoneNumber" value={formData.phoneNumber} onChange={updateFormField} />
                    <FormField label="Address" name="address" value={formData.address} onChange={updateFormField} />
                  </>
              )}

              {activeTab === 'doctors' && (
                  <>
                    <FormField label="Full name" name="fullName" value={formData.fullName} onChange={updateFormField} required />
                    <FormField label="Email address" name="email" type="email" value={formData.email} onChange={updateFormField} required />
                    <FormField label="Phone number" name="phoneNumber" value={formData.phoneNumber} onChange={updateFormField} required />
                    <FormField label="Specialization" name="specialization" value={formData.specialization} onChange={updateFormField} />
                    <FormField label="Qualification" name="qualification" value={formData.qualification} onChange={updateFormField} />
                    <FormField label="Experience (years)" name="experienceYears" type="number" min="0" value={formData.experienceYears} onChange={updateFormField} required />
                    <FormField label="Consultation fee (₹)" name="consultationFee" type="number" min="0" step="0.01" value={formData.consultationFee} onChange={updateFormField} required />
                    <div className="form-group">
                      <label htmlFor="departmentId">Department</label>
                      <select
                          id="departmentId"
                          name="departmentId"
                          value={formData.departmentId}
                          onChange={updateFormField}
                          required
                      >
                        <option value="">Select department</option>
                        {data.departments.map((department) => (
                            <option key={department.id} value={department.id}>
                              {department.departmentName}
                            </option>
                        ))}
                      </select>
                    </div>
                  </>
              )}

              {activeTab === 'departments' && (
                  <>
                    <FormField label="Department name" name="departmentName" value={formData.departmentName} onChange={updateFormField} required />
                    <FormField label="Description" name="description" value={formData.description} onChange={updateFormField} />
                    <FormField label="Location" name="location" value={formData.location} onChange={updateFormField} />
                    <FormField label="Contact number" name="contactNumber" value={formData.contactNumber} onChange={updateFormField} />
                  </>
              )}

              <div className="modal-actions">
                <button
                    type="button"
                    className="secondary-button"
                    onClick={closeForm}
                >
                  Cancel
                </button>
                <button className="primary-button" type="submit" disabled={saving}>
                  {saving ? 'Saving...' : editingId ? 'Save changes' : 'Create record'}
                </button>
              </div>
            </form>
          </section>
        </div>
    )
  }

  function renderOverview() {
    const cards = [
      { label: 'Total patients', value: data.patients.length, icon: '♙' },
      { label: 'Total doctors', value: data.doctors.length, icon: '✚' },
      { label: 'Departments', value: data.departments.length, icon: '▤' },
      { label: 'Appointments', value: data.appointments.length, icon: '▣' },
      { label: 'Bills generated', value: data.bills.length, icon: '₹' },
    ]

    return (
        <>
          <div className="page-heading">
            <div>
              <span className="eyebrow">HOSPITAL MANAGEMENT</span>
              <h1>Dashboard overview</h1>
              <p>Here is a summary of your hospital OPD system.</p>
            </div>
            <button className="secondary-button" onClick={loadOverview}>
              ↻ Refresh
            </button>
          </div>

          <div className="stats-grid">
            {cards.map((card) => (
                <article className="stat-card" key={card.label}>
                  <div className="stat-icon">{card.icon}</div>
                  <div>
                    <p>{card.label}</p>
                    <strong>{pageLoading ? '—' : card.value}</strong>
                  </div>
                </article>
            ))}
          </div>

          <section className="content-card">
            <div className="section-heading">
              <div>
                <h2>Quick access</h2>
                <p>Open a section to manage hospital records.</p>
              </div>
            </div>

            <div className="quick-grid">
              {NAV_ITEMS.filter((item) => item.id !== 'overview').map((item) => (
                  <button
                      className="quick-link"
                      key={item.id}
                      onClick={() => setActiveTab(item.id)}
                  >
                    <span>{item.icon}</span>
                    <strong>{item.label}</strong>
                    <span className="quick-arrow">→</span>
                  </button>
              ))}
            </div>
          </section>

          <section className="content-card">
            <div className="section-heading">
              <div>
                <h2>Recent appointments</h2>
                <p>Latest appointments recorded in the system.</p>
              </div>
              <button
                  className="text-button"
                  onClick={() => setActiveTab('appointments')}
              >
                View all →
              </button>
            </div>

            <AppointmentTable
                appointments={[...data.appointments].slice(-5).reverse()}
                onCancel={cancelAppointment}
                compact
            />
          </section>
        </>
    )
  }

  function renderPatients() {
    return (
        <>
          <PageHeading
              eyebrow="PATIENT MANAGEMENT"
              title="Patients"
              description="Register, view, update, and remove patient records."
              action="Add patient"
              onAction={openCreateForm}
          />
          <section className="content-card">
            <PatientTable
                items={data.patients}
                onEdit={openEditForm}
                onDelete={(id) => deleteEntity('patients', id)}
            />
          </section>
        </>
    )
  }

  function renderDoctors() {
    return (
        <>
          <PageHeading
              eyebrow="DOCTOR MANAGEMENT"
              title="Doctors"
              description="Manage doctor profiles and department assignments."
              action="Add doctor"
              onAction={openCreateForm}
          />
          <section className="content-card">
            <DoctorTable
                items={data.doctors}
                onEdit={openEditForm}
                onDelete={(id) => deleteEntity('doctors', id)}
            />
          </section>
        </>
    )
  }

  function renderDepartments() {
    return (
        <>
          <PageHeading
              eyebrow="DEPARTMENT MANAGEMENT"
              title="Departments"
              description="Manage hospital departments and contact details."
              action="Add department"
              onAction={openCreateForm}
          />
          <section className="content-card">
            <DepartmentTable
                items={data.departments}
                onEdit={openEditForm}
                onDelete={(id) => deleteEntity('departments', id)}
            />
          </section>
        </>
    )
  }

  function renderAppointments() {
    return (
        <>
          <PageHeading
              eyebrow="APPOINTMENT MANAGEMENT"
              title="Appointments"
              description="View appointments and cancel bookings when required."
          />
          <section className="content-card">
            <AppointmentTable
                appointments={[...data.appointments].reverse()}
                onCancel={cancelAppointment}
            />
          </section>
        </>
    )
  }

  function renderBills() {
    return (
        <>
          <PageHeading
              eyebrow="BILLING MANAGEMENT"
              title="Billing"
              description="Review bills and update payment information."
          />
          <section className="content-card">
            <BillTable
                bills={data.bills}
                onUpdate={updateBillPayment}
            />
          </section>
        </>
    )
  }

  function renderReports() {
    return (
        <>
          <PageHeading
              eyebrow="REPORTING"
              title="Hospital reports"
              description="View OPD footfall and workload reports for a selected date."
          />

          <section className="content-card report-filter-card">
            <form className="report-filter" onSubmit={loadReports}>
              <div className="form-group">
                <label htmlFor="reportDate">Report date</label>
                <input
                    id="reportDate"
                    type="date"
                    value={reportDate}
                    onChange={(event) => setReportDate(event.target.value)}
                    required
                />
              </div>
              <button className="primary-button" disabled={reportLoading}>
                {reportLoading ? 'Loading...' : 'Generate reports'}
              </button>
            </form>
          </section>

          {reports && (
              <div className="reports-grid">
                <ReportCard title="OPD footfall" value={reports.footfall} />
                <ReportCard title="Department load" value={reports.departmentLoad} />
                <ReportCard title="Doctor load" value={reports.doctorLoad} />
              </div>
          )}
        </>
    )
  }

  function renderStaff() {
    return (
        <>
          <PageHeading
              eyebrow="USER ACCESS MANAGEMENT"
              title="Staff accounts"
              description="Create staff login accounts and link doctor accounts to doctor profiles."
          />

          <div className="staff-grid">
            <section className="content-card staff-card">
              <div className="section-heading">
                <div>
                  <h2>Create staff account</h2>
                  <p>Create a login account for a hospital team member.</p>
                </div>
              </div>

              <form onSubmit={createStaff}>
                <FormField
                    label="Email address"
                    name="staffEmail"
                    type="email"
                    value={staffEmail}
                    onChange={(event) => setStaffEmail(event.target.value)}
                    required
                />
                <FormField
                    label="Temporary password"
                    name="staffPassword"
                    type="password"
                    value={staffPassword}
                    onChange={(event) => setStaffPassword(event.target.value)}
                    minLength="8"
                    required
                />
                <div className="form-group">
                  <label htmlFor="staffRole">Account role</label>
                  <select
                      id="staffRole"
                      value={staffRole}
                      onChange={(event) => setStaffRole(event.target.value)}
                      required
                  >
                    <option value="DOCTOR">Doctor</option>
                    <option value="RECEPTIONIST">Receptionist</option>
                  </select>
                </div>
                <button className="primary-button" disabled={staffSaving}>
                  {staffSaving ? 'Creating...' : 'Create account'}
                </button>
              </form>
            </section>

            <section className="content-card staff-card">
              <div className="section-heading">
                <div>
                  <h2>Link doctor account</h2>
                  <p>Connect an existing login email to a doctor profile.</p>
                </div>
              </div>

              <form onSubmit={linkDoctorAccount}>
                <FormField
                    label="Doctor account email"
                    name="linkEmail"
                    type="email"
                    value={linkEmail}
                    onChange={(event) => setLinkEmail(event.target.value)}
                    required
                />
                <div className="form-group">
                  <label htmlFor="linkDoctorId">Doctor profile</label>
                  <select
                      id="linkDoctorId"
                      value={linkDoctorId}
                      onChange={(event) => setLinkDoctorId(event.target.value)}
                      required
                  >
                    <option value="">Select doctor</option>
                    {data.doctors.map((doctor) => (
                        <option key={doctor.id} value={doctor.id}>
                          {doctor.fullName} (ID: {doctor.id})
                        </option>
                    ))}
                  </select>
                </div>
                <button className="primary-button" disabled={staffSaving}>
                  {staffSaving ? 'Linking...' : 'Link doctor account'}
                </button>
              </form>
            </section>
          </div>
        </>
    )
  }

  function renderActiveSection() {
    switch (activeTab) {
      case 'overview':
        return renderOverview()
      case 'patients':
        return renderPatients()
      case 'doctors':
        return renderDoctors()
      case 'departments':
        return renderDepartments()
      case 'appointments':
        return renderAppointments()
      case 'bills':
        return renderBills()
      case 'reports':
        return renderReports()
      case 'staff':
        return renderStaff()
      default:
        return renderOverview()
    }
  }

    return (
        <main className="admin-layout">
          <aside className="sidebar">
            <div className="sidebar-brand">
              <div className="brand-icon">+</div>
              <div>
                <strong>Hospital OPD</strong>
                <span>Management portal</span>
              </div>
            </div>

            <div className="sidebar-section-label">WORKSPACE</div>

            <nav className="sidebar-nav">
              {NAV_ITEMS.map((item) => (
                  <button
                      className={`nav-item ${activeTab === item.id ? 'active' : ''}`}
                      key={item.id}
                      onClick={() => {
                        setActiveTab(item.id)
                        setShowForm(false)
                        setNotice('')
                        setPageError('')
                      }}
                  >
                    <span className="nav-icon">{item.icon}</span>
                    <span>{item.label}</span>
                  </button>
              ))}
            </nav>

            <div className="sidebar-bottom">
              <div className="sidebar-user">
                <div className="avatar">A</div>
                <div className="sidebar-user-info">
                  <strong>Administrator</strong>
                  <span>{user.email}</span>
                </div>
              </div>
              <button className="sidebar-logout" onClick={onLogout}>
                ↪ Sign out
              </button>
            </div>
          </aside>

          <section className="main-panel">
            <header className="dashboard-topbar">
              <div>
                <span className="topbar-caption">HOSPITAL OPD / ADMIN</span>
                <strong>{NAV_ITEMS.find((item) => item.id === activeTab)?.label}</strong>
              </div>
              <div className="topbar-right">
                <span className="admin-role-pill">ADMIN</span>
                <span className="topbar-email">{user.email}</span>
                <button className="logout-button" onClick={onLogout}>
                  Logout
                </button>
              </div>
            </header>

            <div className="dashboard-content">
              {pageError && (
                  <div className="alert error-alert" role="alert">
                    {pageError}
                    <button onClick={() => setPageError('')} aria-label="Dismiss error">×</button>
                  </div>
              )}

              {notice && (
                  <div className="alert success-alert" role="status">
                    {notice}
                    <button onClick={() => setNotice('')} aria-label="Dismiss message">×</button>
                  </div>
              )}

              {pageLoading ? (
                  <div className="loading-panel">
                    <div className="loading-spinner" />
                    <p>Loading hospital records...</p>
                  </div>
              ) : (
                  renderActiveSection()
              )}
            </div>
          </section>

          {renderEntityForm()}
        </main>
    )
}

function FormField({
                     label,
                     name,
                     value,
                     onChange,
                     type = 'text',
                     required = false,
                     placeholder = '',
                     min,
                     minLength,
                     step,
                   }) {
  return (
      <div className="form-group">
        <label htmlFor={name}>{label}</label>
        <input
            id={name}
            name={name}
            type={type}
            value={value ?? ''}
            onChange={onChange}
            required={required}
            placeholder={placeholder}
            min={min}
            minLength={minLength}
            step={step}
        />
      </div>
  )
}

function PageHeading({ eyebrow, title, description, action, onAction }) {
  return (
      <div className="page-heading">
        <div>
          <span className="eyebrow">{eyebrow}</span>
          <h1>{title}</h1>
          <p>{description}</p>
        </div>
        {action && (
            <button className="primary-button" onClick={onAction}>
              + {action}
            </button>
        )}
      </div>
  )
}

function EmptyTable({ columns, message = 'No records found.' }) {
  return (
      <tr>
        <td colSpan={columns} className="empty-cell">{message}</td>
      </tr>
  )
}

function PatientTable({ items, onEdit, onDelete }) {
  return (
      <div className="table-wrap">
        <table>
          <thead>
          <tr>
            <th>ID</th>
            <th>Patient</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Gender</th>
            <th>Actions</th>
          </tr>
          </thead>
          <tbody>
          {items.length === 0 ? (
              <EmptyTable columns={6} message="No patient records found." />
          ) : items.map((item) => (
              <tr key={item.id}>
                <td>#{item.id}</td>
                <td><strong>{item.fullName || '—'}</strong></td>
                <td>{item.email || '—'}</td>
                <td>{item.phoneNumber || '—'}</td>
                <td>{item.gender || '—'}</td>
                <td>
                  <div className="table-actions">
                    <button className="small-action" onClick={() => onEdit(item)}>Edit</button>
                    <button className="small-action danger-action" onClick={() => onDelete(item.id)}>Delete</button>
                  </div>
                </td>
              </tr>
          ))}
          </tbody>
        </table>
      </div>
  )
}

function DoctorTable({ items, onEdit, onDelete }) {
  return (
      <div className="table-wrap">
        <table>
          <thead>
          <tr>
            <th>ID</th>
            <th>Doctor</th>
            <th>Specialization</th>
            <th>Department</th>
            <th>Experience</th>
            <th>Fee</th>
            <th>Actions</th>
          </tr>
          </thead>
          <tbody>
          {items.length === 0 ? (
              <EmptyTable columns={7} message="No doctor records found." />
          ) : items.map((item) => (
              <tr key={item.id}>
                <td>#{item.id}</td>
                <td>
                  <strong>{item.fullName || '—'}</strong>
                  <span className="table-subtext">{item.email || ''}</span>
                </td>
                <td>{item.specialization || '—'}</td>
                <td>{item.department?.departmentName || '—'}</td>
                <td>{item.experienceYears ?? '—'} years</td>
                <td>{formatAmount(item.consultationFee)}</td>
                <td>
                  <div className="table-actions">
                    <button className="small-action" onClick={() => onEdit(item)}>Edit</button>
                    <button className="small-action danger-action" onClick={() => onDelete(item.id)}>Delete</button>
                  </div>
                </td>
              </tr>
          ))}
          </tbody>
        </table>
      </div>
  )
}

function DepartmentTable({ items, onEdit, onDelete }) {
  return (
      <div className="table-wrap">
        <table>
          <thead>
          <tr>
            <th>ID</th>
            <th>Department</th>
            <th>Description</th>
            <th>Location</th>
            <th>Contact</th>
            <th>Actions</th>
          </tr>
          </thead>
          <tbody>
          {items.length === 0 ? (
              <EmptyTable columns={6} message="No department records found." />
          ) : items.map((item) => (
              <tr key={item.id}>
                <td>#{item.id}</td>
                <td><strong>{item.departmentName || '—'}</strong></td>
                <td>{item.description || '—'}</td>
                <td>{item.location || '—'}</td>
                <td>{item.contactNumber || '—'}</td>
                <td>
                  <div className="table-actions">
                    <button className="small-action" onClick={() => onEdit(item)}>Edit</button>
                    <button className="small-action danger-action" onClick={() => onDelete(item.id)}>Delete</button>
                  </div>
                </td>
              </tr>
          ))}
          </tbody>
        </table>
      </div>
  )
}

function AppointmentTable({ appointments, onCancel, compact = false }) {
  return (
      <div className="table-wrap">
        <table>
          <thead>
          <tr>
            <th>ID</th>
            <th>Patient</th>
            <th>Doctor</th>
            <th>Date</th>
            <th>Time</th>
            <th>Token</th>
            <th>Status</th>
            {!compact && <th>Action</th>}
          </tr>
          </thead>
          <tbody>
          {appointments.length === 0 ? (
              <EmptyTable columns={compact ? 7 : 8} message="No appointments found." />
          ) : appointments.map((item) => (
              <tr key={item.id}>
                <td>#{item.id}</td>
                <td>{item.patient?.fullName || '—'}</td>
                <td>{item.doctor?.fullName || '—'}</td>
                <td>{formatDate(item.appointmentDate)}</td>
                <td>{item.appointmentTime || '—'}</td>
                <td>{item.tokenNumber ?? '—'}</td>
                <td><StatusPill value={item.status} /></td>
                {!compact && (
                    <td>
                      {`${item.status || ''}`.toUpperCase() !== 'CANCELLED' ? (
                          <button className="small-action danger-action" onClick={() => onCancel(item.id)}>
                            Cancel
                          </button>
                      ) : '—'}
                    </td>
                )}
              </tr>
          ))}
          </tbody>
        </table>
      </div>
  )
}

function BillTable({ bills, onUpdate }) {
  const [paymentChoices, setPaymentChoices] = useState({})

  function updateChoice(id, field, value) {
    setPaymentChoices((current) => ({
      ...current,
      [id]: {
        ...current[id],
        [field]: value,
      },
    }))
  }

  return (
      <div className="table-wrap">
        <table>
          <thead>
          <tr>
            <th>Bill</th>
            <th>Invoice</th>
            <th>Appointment</th>
            <th>Patient</th>
            <th>Total amount</th>
            <th>Payment status</th>
            <th>Payment method</th>
            <th>Update</th>
          </tr>
          </thead>
          <tbody>
          {bills.length === 0 ? (
              <EmptyTable columns={8} message="No bills found." />
          ) : bills.map((bill) => {
            const choice = paymentChoices[bill.id] || {}
            const status = choice.status ?? bill.paymentStatus ?? 'PENDING'
            const method = choice.method ?? bill.paymentMethod ?? ''

            return (
                <tr key={bill.id}>
                  <td>#{bill.id}</td>
                  <td>{bill.invoiceNumber || '—'}</td>
                  <td>#{bill.appointment?.id ?? '—'}</td>
                  <td>{bill.appointment?.patient?.fullName || '—'}</td>
                  <td><strong>{formatAmount(bill.totalAmount)}</strong></td>
                  <td>
                    <select
                        className="table-select"
                        value={status}
                        onChange={(event) => updateChoice(bill.id, 'status', event.target.value)}
                    >
                      <option value="PENDING">PENDING</option>
                      <option value="PAID">PAID</option>
                      <option value="FAILED">FAILED</option>
                      <option value="REFUNDED">REFUNDED</option>
                    </select>
                  </td>
                  <td>
                    <select
                        className="table-select"
                        value={method}
                        onChange={(event) => updateChoice(bill.id, 'method', event.target.value)}
                    >
                      <option value="">Not specified</option>
                      <option value="CASH">CASH</option>
                      <option value="CARD">CARD</option>
                      <option value="UPI">UPI</option>
                      <option value="ONLINE">ONLINE</option>
                    </select>
                  </td>
                  <td>
                    <button
                        className="small-action"
                        onClick={() => onUpdate(bill, status, method)}
                    >
                      Save
                    </button>
                  </td>
                </tr>
            )
          })}
          </tbody>
        </table>
      </div>
  )
}

function StatusPill({ value }) {
  const status = `${value || 'UNKNOWN'}`.toUpperCase()
  const className = status.toLowerCase().replaceAll('_', '-')

  return <span className={`status-pill status-${className}`}>{status}</span>
}

function ReportCard({ title, value }) {
  return (
      <section className="content-card report-card">
        <h2>{title}</h2>
        {value && typeof value === 'object' ? (
            <div className="report-values">
              {Object.entries(value).map(([key, item]) => (
                  <div className="report-row" key={key}>
                    <span>{key}</span>
                    <strong>{String(item)}</strong>
                  </div>
              ))}
            </div>
        ) : (
            <strong className="report-main-value">{String(value ?? '—')}</strong>
        )}
      </section>
  )
}

export default AdminDashboard
