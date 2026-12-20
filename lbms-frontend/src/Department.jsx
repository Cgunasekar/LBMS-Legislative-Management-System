import { useEffect, useState } from 'react'

function Department({ onBack }) {

  const [departments, setDepartments] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
const [departmentName, setDepartmentName] = useState('')
const [departmentCode, setDepartmentCode] = useState('')
const [description, setDescription] = useState('')
const [editId, setEditId] = useState(null)
const [isEditing, setIsEditing] = useState(false)
  useEffect(() => {
    fetchDepartments()
  }, [])

const handleAddDepartment = async (e) => {
  e.preventDefault()
  try {
    const token = localStorage.getItem('token')

    const response = await fetch(
      'http://localhost:8090/departments',
      {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify({
          departmentName,
          departmentCode,
          description
        })
      }
    )

    if (!response.ok) {
      const errorText = await response.text()
      throw new Error(errorText || 'Failed to add department')
    }

    alert('Department added successfully!')

    setDepartmentName('')
    setDepartmentCode('')
    setDescription('')

    fetchDepartments()

  } catch (err) {
    alert(err.message)
  }
}
const handleEditDepartment = (department) => {
  setEditId(department.id)
  setDepartmentName(department.departmentName)
  setDepartmentCode(department.departmentCode)
  setDescription(department.description)
  setIsEditing(true)
}
const handleUpdateDepartment = async (e) => {
  e.preventDefault()

  try {
    const token = localStorage.getItem('token')

    const response = await fetch(
      `http://localhost:8090/departments/${editId}`,
      {
        method: 'PUT',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify({
          departmentName,
          departmentCode,
          description
        })
      }
    )

    if (!response.ok) {
      const errorText = await response.text()
      throw new Error(errorText || 'Failed to update department')
    }

    alert('Department updated successfully!')

    setDepartmentName('')
    setDepartmentCode('')
    setDescription('')
    setEditId(null)
    setIsEditing(false)

    fetchDepartments()

  } catch (err) {
    alert(err.message)
  }
}
const handleDeleteDepartment = async (id) => {
  const confirmDelete = window.confirm(
    'Are you sure you want to delete this department?'
  )

  if (!confirmDelete) return

  try {
    const token = localStorage.getItem('token')

    const response = await fetch(
      `http://localhost:8090/departments/${id}`,
      {
        method: 'DELETE',
        headers: {
          'Authorization': `Bearer ${token}`
        }
      }
    )

    if (!response.ok) {
      const errorText = await response.text()
      throw new Error(errorText || 'Failed to delete department')
    }

    alert('Department deleted successfully!')

    fetchDepartments()

  } catch (err) {
    alert(err.message)
  }
}
  const fetchDepartments = async () => {
    try {
      const token = localStorage.getItem('token')

      const response = await fetch(
        'http://localhost:8090/departments',
        {
          method: 'GET',
          headers: {
            'Authorization': `Bearer ${token}`
          }
        }
      )

      if (!response.ok) {
  const errorText = await response.text()
  throw new Error(`Status: ${response.status} - ${errorText}`)
}
      const data = await response.json()
      setDepartments(data)

    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="dashboard-content">

      <button onClick={onBack}>Back to Dashboard</button>

      <h2>Department Management</h2>
<h3>Add New Department</h3>

<form
  onSubmit={isEditing ? handleUpdateDepartment : handleAddDepartment}
  className="department-form"
>
    <button type="submit">
  {isEditing ? 'Update Department' : 'Add Department'}
</button>

  <input
    type="text"
    placeholder="Department Name"
    value={departmentName}
    onChange={(e) => setDepartmentName(e.target.value)}
    required
  />

  <input
    type="text"
    placeholder="Department Code"
    value={departmentCode}
    onChange={(e) => setDepartmentCode(e.target.value)}
    required
  />

  <textarea
    placeholder="Description"
    value={description}
    onChange={(e) => setDescription(e.target.value)}
  />

  <button type="submit">
    Add Department
  </button>
{isEditing && (
  <button
    type="button"
    onClick={() => {
      setDepartmentName('')
      setDepartmentCode('')
      setDescription('')
      setEditId(null)
      setIsEditing(false)
    }}
  >
    Cancel
  </button>
)}
</form>
      {loading && <p>Loading departments...</p>}

      {error && <p>{error}</p>}

      {!loading && !error && (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Department Name</th>
              <th>Department Code</th>
              <th>Description</th>
            </tr>
          </thead>

          <tbody>
            {departments.map((department) => (
              <tr key={department.id}>
                <td>{department.id}</td>
                <td>{department.departmentName}</td>
                <td>{department.departmentCode}</td>
                <td>{department.description}</td>
           <td>
  <button onClick={() => handleEditDepartment(department)}>
    Edit
  </button>

  <button
    onClick={() => handleDeleteDepartment(department.id)}
    style={{ marginLeft: '10px', backgroundColor: 'red', color: 'white' }}
  >
    Delete
  </button>
</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}

    </div>
  )
}

export default Department