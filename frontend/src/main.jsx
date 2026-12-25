import { createRoot } from 'react-dom/client'
import { BrowserRouter, NavLink, Routes, Route } from 'react-router-dom'
import { Dashboard, Students, Courses, Enrollments } from './pages'
import './style.css'

createRoot(document.getElementById('root')).render(
  <BrowserRouter>
    <nav>
      <h2>CampusFlow</h2>
      <NavLink to="/">Dashboard</NavLink>
      <NavLink to="/students">Students</NavLink>
      <NavLink to="/courses">Courses</NavLink>
      <NavLink to="/enrollments">Enrollments</NavLink>
    </nav>
    <main>
      <Routes>
        <Route path="/" element={<Dashboard />} />
        <Route path="/students" element={<Students />} />
        <Route path="/courses" element={<Courses />} />
        <Route path="/enrollments" element={<Enrollments />} />
      </Routes>
    </main>
  </BrowserRouter>
)
