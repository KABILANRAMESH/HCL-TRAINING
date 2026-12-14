import { useState } from 'react'
import './App.css'
import { getErrorMessage } from './services/api'
import AdminDashboard from './admin/AdminDashboard'
import PatientDashboard from './patient/PatientDashboard'
import DoctorDashboard from './doctor/DoctorDashboard'
import ReceptionistDashboard from './receptionist/ReceptionistDashboard'

const API_BASE_URL = 'http://localhost:8080/api/v1'

function getRoleName(role) {
  return `${role || ''}`.replace(/^ROLE_/, '').toUpperCase()
}

function App() {
  const [isRegister, setIsRegister] = useState(false)
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [confirmPassword, setConfirmPassword] = useState('')
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')
  const [message, setMessage] = useState('')

  const [user, setUser] = useState(() => {
    const token = localStorage.getItem('opd_token')
    const savedEmail = localStorage.getItem('opd_email')
    const role = localStorage.getItem('opd_role')

    if (token && savedEmail && role) {
      return { token, email: savedEmail, role }
    }

    return null
  })

  const role = getRoleName(user?.role)

  function saveUser(authData) {
    localStorage.setItem('opd_token', authData.token)
    localStorage.setItem('opd_email', authData.email)
    localStorage.setItem('opd_role', authData.role)

    setUser(authData)
    setEmail('')
    setPassword('')
    setConfirmPassword('')
    setError('')
    setMessage('')
  }

  async function handleSubmit(event) {
    event.preventDefault()
    setError('')
    setMessage('')

    if (isRegister && password !== confirmPassword) {
      setError('Passwords do not match.')
      return
    }

    if (isRegister && password.length < 8) {
      setError('Password must contain at least 8 characters.')
      return
    }

    try {
      setLoading(true)
      const endpoint = isRegister ? '/auth/register' : '/auth/login'

      const response = await fetch(`${API_BASE_URL}${endpoint}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          email: email.trim(),
          password,
        }),
      })

      const responseText = await response.text()
      let result = null

      try {
        result = responseText ? JSON.parse(responseText) : null
      } catch {
        result = null
      }

      if (!response.ok) {
        throw new Error(
            result?.message ||
            result?.error ||
            `Request failed (${response.status}). Please check your details.`,
        )
      }

      if (!result?.token || !result?.email || !result?.role) {
        throw new Error('The server returned an unexpected login response.')
      }

      saveUser(result)
    } catch (err) {
      setError(getErrorMessage(err))
    } finally {
      setLoading(false)
    }
  }

  function handleLogout() {
    localStorage.removeItem('opd_token')
    localStorage.removeItem('opd_email')
    localStorage.removeItem('opd_role')
    setUser(null)
    setIsRegister(false)
    setError('')
    setMessage('')
  }

  function switchMode() {
    setIsRegister((current) => !current)
    setError('')
    setMessage('')
    setPassword('')
    setConfirmPassword('')
  }

  if (user) {
    if (role === 'ADMIN') {
      return <AdminDashboard user={user} onLogout={handleLogout} />
    }

    if (role === 'PATIENT') {
      return <PatientDashboard user={user} onLogout={handleLogout} />
    }

    if (role === 'DOCTOR') {
      return <DoctorDashboard user={user} onLogout={handleLogout} />
    }

    if (role === 'RECEPTIONIST') {
      return <ReceptionistDashboard user={user} onLogout={handleLogout} />
    }

    return (
        <main className="dashboard-page">
          <section className="welcome-card">
            <h1>Unsupported account role</h1>
            <p>Please contact the hospital administrator.</p>
            <button className="logout-button" onClick={handleLogout}>Logout</button>
          </section>
        </main>
    )
  }

  return (
      <main className="auth-page">
        <section className="auth-visual">
          <div className="visual-content">
            <div className="brand visual-brand">
              <div className="brand-icon">+</div>
              <span>Hospital OPD</span>
            </div>

            <div className="visual-message">
              <span className="visual-tag">HEALTHCARE MANAGEMENT SYSTEM</span>
              <h1>Better care.<br />Simpler management.</h1>
              <p>
                A smarter way to manage appointments, patients,
                doctors and hospital operations.
              </p>
            </div>

            <div className="visual-footer">
              Hospital OPD Management System
            </div>
          </div>
        </section>

        <section className="auth-panel">
          <div className="auth-container">
            <div className="mobile-brand brand">
              <div className="brand-icon">+</div>
              <span>Hospital OPD</span>
            </div>

            <div className="form-heading">
            <span className="eyebrow">
              {isRegister ? 'CREATE YOUR ACCOUNT' : 'WELCOME BACK'}
            </span>
              <h2>
                {isRegister ? 'Patient Registration' : 'Sign in to your account'}
              </h2>
              <p>
                {isRegister
                    ? 'Create an account to access hospital services.'
                    : 'Enter your credentials to continue.'}
              </p>
            </div>

            {error && <div className="alert error-alert" role="alert">{error}</div>}
            {message && <div className="alert success-alert" role="status">{message}</div>}

            <form onSubmit={handleSubmit}>
              <div className="form-group">
                <label htmlFor="email">Email address</label>
                <input
                    id="email"
                    type="email"
                    placeholder="you@example.com"
                    value={email}
                    onChange={(event) => setEmail(event.target.value)}
                    required
                    autoComplete="email"
                />
              </div>

              <div className="form-group">
                <label htmlFor="password">Password</label>
                <input
                    id="password"
                    type="password"
                    placeholder="Enter your password"
                    value={password}
                    onChange={(event) => setPassword(event.target.value)}
                    required
                    minLength={8}
                    autoComplete={isRegister ? 'new-password' : 'current-password'}
                />
              </div>

              {isRegister && (
                  <div className="form-group">
                    <label htmlFor="confirmPassword">Confirm password</label>
                    <input
                        id="confirmPassword"
                        type="password"
                        placeholder="Re-enter your password"
                        value={confirmPassword}
                        onChange={(event) => setConfirmPassword(event.target.value)}
                        required
                        minLength={8}
                        autoComplete="new-password"
                    />
                  </div>
              )}

              <button className="submit-button" type="submit" disabled={loading}>
                {loading
                    ? 'Please wait...'
                    : isRegister
                        ? 'Create patient account'
                        : 'Sign in'}
              </button>
            </form>

            <div className="switch-mode">
              {isRegister
                  ? 'Already have an account?'
                  : "Don't have a patient account?"}
              <button type="button" onClick={switchMode}>
                {isRegister ? 'Sign in' : 'Register'}
              </button>
            </div>

            <p className="security-note">
              Secure access powered by JWT authentication.
            </p>
          </div>
        </section>
      </main>
  )
}

export default App
