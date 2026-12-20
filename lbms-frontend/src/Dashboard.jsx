import { useState } from 'react'
import Department from './Department'

function Dashboard({ onLogout }) {

  const [activePage, setActivePage] = useState('dashboard')

  if (activePage === 'departments') {
    return (
      <Department
        onBack={() => setActivePage('dashboard')}
      />
    )
  }

  return (
    <div className="dashboard">

      <header className="dashboard-header">
        <h1>LBMS</h1>
        <button onClick={onLogout}>Logout</button>
      </header>

      <main className="dashboard-content">

        <h2>Welcome to LBMS Dashboard</h2>
        <p>Legislative Business Management System</p>

        <div className="dashboard-cards">

          <div
            className="dashboard-card"
            onClick={() => setActivePage('departments')}
            style={{ cursor: 'pointer' }}
          >
            <h3>Departments</h3>
            <p>Manage Departments</p>
          </div>

          <div className="dashboard-card">
            <h3>Employees</h3>
            <p>Manage Employees</p>
          </div>

          <div className="dashboard-card">
            <h3>Legislative</h3>
            <p>Manage Legislative Business</p>
          </div>

          <div className="dashboard-card">
            <h3>Approvals</h3>
            <p>Manage Approval Workflow</p>
          </div>

        </div>

      </main>
    </div>
  )
}

export default Dashboard