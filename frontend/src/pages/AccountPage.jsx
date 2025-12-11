import React, {useEffect, useState} from 'react'
import api from '../utils/api'
import { useParams } from 'react-router-dom'

export default function AccountPage(){
  const { id } = useParams()
  const [account, setAccount] = useState(null)
  const [amount, setAmount] = useState('')

  useEffect(()=>{
    api.get('/api/accounts/' + id)
      .then(r=> setAccount(r.data))
      .catch(e=> console.warn('load', e))
  },[id])

  function post(action){
    api.post(`/api/accounts/${id}/${action}`, { amount })
      .then(()=> alert('Success'))
      .catch(e=> alert('Error: '+ (e?.response?.data || e.message)))
  }

  if(!account) return <div className="p-6">Loading...</div>
  return (
    <div className="p-6">
      <h1 className="text-xl">Account {account.id}</h1>
      <p>Type: {account.accountType}</p>
      <p>Balance: ₹{account.balance}</p>

      <div className="mt-4">
        <input value={amount} onChange={e=>setAmount(e.target.value)} placeholder="amount" className="border p-2 mr-2" />
        <button onClick={()=>post('deposit')} className="px-3 py-1 border">Deposit</button>
        <button onClick={()=>post('withdraw')} className="px-3 py-1 border ml-2">Withdraw</button>
      </div>
    </div>
  )
}
