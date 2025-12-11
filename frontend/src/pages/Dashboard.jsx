import React, {useEffect, useState} from 'react'
import api from '../utils/api'
import { Link } from 'react-router-dom'

export default function Dashboard(){
  const [accounts, setAccounts] = useState([])

  useEffect(()=>{
    api.get('/api/accounts')
      .then(r=> setAccounts(r.data || []))
      .catch(e=> console.warn('Could not load accounts', e))
  },[])

  return (
    <div className="p-6">
      <h1 className="text-2xl mb-4">Accounts</h1>
      <ul>
        {accounts.length===0 && <li>No accounts yet (create via backend)</li>}
        {accounts.map(a=>(
          <li key={a.id} className="mb-2">
            <Link to={`/account/${a.id}`} className="underline">{a.accountType} - {a.id} - ₹{a.balance}</Link>
          </li>
        ))}
      </ul>
    </div>
  )
}
