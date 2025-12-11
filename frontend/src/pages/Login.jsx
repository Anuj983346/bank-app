import React, {useState} from 'react'
import axios from 'axios'

export default function Login(){
  const [username,setUsername]=useState('')
  const [password,setPassword]=useState('')
  const base = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080'

  async function doLogin(e){
    e.preventDefault()
    try {
      const res = await axios.post(`${base}/api/auth/login`, { username, password })
      const token = res.data.token
      localStorage.setItem('jwt', token)
      alert('Login successful')
      window.location.href = '/'
    } catch (err) {
      alert('Login failed')
    }
  }

  return (
    <div className="p-6">
      <h2 className="text-xl mb-4">Login</h2>
      <form onSubmit={doLogin}>
        <input className="border p-2 block mb-2" placeholder="username" value={username} onChange={e=>setUsername(e.target.value)} />
        <input type="password" className="border p-2 block mb-2" placeholder="password" value={password} onChange={e=>setPassword(e.target.value)} />
        <button className="px-3 py-1 border" type="submit">Login</button>
      </form>
    </div>
  )
}
