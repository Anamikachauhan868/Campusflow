import { useEffect, useState } from 'react'
import axios from 'axios'

const api = axios.create({ baseURL: import.meta.env.DEV ? 'http://localhost:8080/api' : '/api' })

function useData(url, start = []) {
  const [data, setData] = useState(start)
  const load = () => api.get(url).then(r => setData(r.data)).catch(() => alert('Backend is not running'))
  useEffect(() => { load() }, [])
  return [data, load]
}

async function save(e, url, body, load) {
  e.preventDefault()
  const form = e.target
  try {
    await api.post(url, body(Object.fromEntries(new FormData(form))))
    form.reset()
    load()
  } catch (err) {
    alert(typeof err.response?.data === 'string' ? err.response.data : 'Please check the details')
  }
}

const Table = ({ head, rows }) => (
  <table>
    <thead><tr>{head.map(h => <th key={h}>{h}</th>)}</tr></thead>
    <tbody>{rows.map((r, i) => <tr key={i}>{r.map((c, j) => <td key={j}>{c}</td>)}</tr>)}</tbody>
  </table>
)

const Select = ({ name, label, items, text }) => (
  <select name={name} required defaultValue="">
    <option value="" disabled>{label}</option>
    {items.map(i => <option key={i.id} value={i.id}>{text(i)}</option>)}
  </select>
)

export function Dashboard() {
  const [counts] = useData('/dashboard', {})
  const [list] = useData('/enrollments')
  return <>
    <h1>Dashboard</h1>
    <div className="cards">
      {Object.entries(counts).map(([k, v]) => <div key={k}><span>{{ students: '🎓', courses: '📚', enrollments: '📝', departments: '🏫' }[k]} {k}</span><b>{v}</b></div>)}
    </div>
    <h3>Recent enrollments</h3>
    <Table head={['Student', 'Course', 'Department']}
      rows={list.slice(-6).reverse().map(e => [e.student.name, e.course.title, e.student.department.name])} />
  </>
}

export function Students() {
  const [search, setSearch] = useState('')
  const [open, setOpen] = useState(false)
  const [students, load] = useData('/students')
  const [departments] = useData('/departments')
  const body = f => ({ rollNo: f.rollNo, name: f.name, email: f.email,
    profile: { phone: f.phone, address: f.address }, department: { id: f.department } })
  const remove = id => confirm('Delete this student?') && api.delete(`/students/${id}`).then(load)
  return <>
    <h1>Students</h1>
    <div className="toolbar">
      <input placeholder="Search by name or roll number" value={search} onChange={e => setSearch(e.target.value)} />
      <button onClick={() => setOpen(!open)}>{open ? 'Close' : 'Add student'}</button>
    </div>
    {open && <form onSubmit={e => save(e, '/students', body, load)}>
      <input name="rollNo" placeholder="Roll no." required />
      <input name="name" placeholder="Name" required />
      <input name="email" type="email" placeholder="Email" required />
      <input name="phone" placeholder="Phone" />
      <input name="address" placeholder="Address" />
      <Select name="department" label="Department" items={departments} text={d => d.name} />
      <button>Save</button>
    </form>}
    <Table head={['Roll no.', 'Name', 'Email', 'Phone', 'Department', '']}
      rows={students.filter(s => `${s.name} ${s.rollNo}`.toLowerCase().includes(search.toLowerCase())).map(s => [s.rollNo, s.name, s.email, s.profile?.phone, s.department.name,
        <button onClick={() => remove(s.id)}>Delete</button>])} />
  </>
}

export function Courses() {
  const [courses, load] = useData('/courses')
  return <>
    <h1>Courses</h1>
    <form onSubmit={e => save(e, '/courses', f => f, load)}>
      <input name="code" placeholder="Course code" required />
      <input name="title" placeholder="Course title" required />
      <button>Add course</button>
    </form>
    <Table head={['Code', 'Title']} rows={courses.map(c => [c.code, c.title])} />
  </>
}

export function Enrollments() {
  const [list, load] = useData('/enrollments')
  const [students] = useData('/students')
  const [courses] = useData('/courses')
  return <>
    <h1>Enrollments</h1>
    <form onSubmit={e => save(e, '/enrollments', f => ({ student: { id: f.student }, course: { id: f.course } }), load)}>
      <Select name="student" label="Student" items={students} text={s => `${s.rollNo} - ${s.name}`} />
      <Select name="course" label="Course" items={courses} text={c => c.title} />
      <button>Enroll</button>
    </form>
    <Table head={['Student', 'Course']} rows={list.map(e => [e.student.name, e.course.title])} />
  </>
}
