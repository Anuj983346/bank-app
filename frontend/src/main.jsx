import React from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom'
import Dashboard from './pages/Dashboard'
import AccountPage from './pages/AccountPage'
import Login from './pages/Login'
import './index.css'

function App(){
  return (
    <BrowserRouter>
      <nav className="p-4 shadow">
        <Link to="/" className="mr-4">Dashboard</Link>
        <Link to="/login">Login</Link>
      </nav>
      <Routes>
        <Route path="/" element={<Dashboard/>} />
        <Route path="/account/:id" element={<AccountPage/>} />
        <Route path="/login" element={<Login/>} />
      </Routes>
    </BrowserRouter>
  )
}

createRoot(document.getElementById('root')).render(<App/>)
