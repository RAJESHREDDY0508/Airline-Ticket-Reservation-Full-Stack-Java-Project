import React, { useState } from 'react'
import axios from 'axios'
const api = axios.create({ baseURL: '/api', timeout: 10000 })
export default function App(){
  const [token,setToken]=useState(localStorage.getItem('token')||'')
  const [search,setSearch]=useState({source:'DEL',destination:'GAU',date:''})
  const [flights,setFlights]=useState([])
  const [book,setBook]=useState({flightCode:'',date:'',passengerName:'',age:30,gender:'Male',seatClass:'ECONOMY'})
  const [pnr,setPnr]=useState('')
  const [result,setResult]=useState('')
  const authHeaders = token?{Authorization:`Bearer ${token}`}:{}
  const login = async e=>{e.preventDefault(); const {data}=await axios.post('/auth/login',{username:'admin',password:'password'}); localStorage.setItem('token',data.token); setToken(data.token); alert('Logged in!')}
  const doSearch = async e=>{e.preventDefault(); const {data}=await api.get('/flights',{params:search,headers:authHeaders}); setFlights(data)}
  const doBook = async e=>{e.preventDefault(); const {data}=await api.post('/reservations',book,{headers:{...authHeaders,'Content-Type':'application/json'}}); setResult(JSON.stringify(data,null,2))}
  const findPNR = async e=>{e.preventDefault(); const {data}=await api.get(`/reservations/${pnr}`,{headers:authHeaders}); setResult(JSON.stringify(data,null,2))}
  const cancelPNR = async ()=>{const {data}=await api.delete(`/reservations/${pnr}`,{headers:authHeaders}); setResult(JSON.stringify(data,null,2))}
  return (<div style={{fontFamily:'system-ui,Arial',padding:16}}>
    <h2>Airline Reservation (Full Stack)</h2>
    {!token && <form onSubmit={login} style={{marginBottom:16}}><button>Login as admin</button><small style={{marginLeft:8}}>admin/password</small></form>}
    <section style={{display:'grid',gridTemplateColumns:'repeat(auto-fit,minmax(320px,1fr))',gap:16}}>
      <div style={{border:'1px solid #ddd',borderRadius:12,padding:12}}>
        <h3>Search Flights</h3>
        <form onSubmit={doSearch}>
          <label>From <input value={search.source} onChange={e=>setSearch({...search,source:e.target.value})}/></label><br/>
          <label>To <input value={search.destination} onChange={e=>setSearch({...search,destination:e.target.value})}/></label><br/>
          <label>Date <input type="date" value={search.date} onChange={e=>setSearch({...search,date:e.target.value})}/></label><br/>
          <button disabled={!token}>Search</button>
        </form>
        <ul>{flights.map(f=><li key={f.id}><b>{f.code}</b> {f.source} → {f.destination} @{f.departureTime} (₹{f.economyFare})</li>)}</ul>
      </div>
      <div style={{border:'1px solid #ddd',borderRadius:12,padding:12}}>
        <h3>Book</h3>
        <form onSubmit={doBook}>
          <label>Flight Code <input value={book.flightCode} onChange={e=>setBook({...book,flightCode:e.target.value})}/></label><br/>
          <label>Date <input type="date" value={book.date} onChange={e=>setBook({...book,date:e.target.value})}/></label><br/>
          <label>Name <input value={book.passengerName} onChange={e=>setBook({...book,passengerName:e.target.value})}/></label><br/>
          <label>Age <input type="number" value={book.age} onChange={e=>setBook({...book,age:Number(e.target.value)})}/></label><br/>
          <label>Gender <select value={book.gender} onChange={e=>setBook({...book,gender:e.target.value})}><option>Male</option><option>Female</option><option>Other</option></select></label><br/>
          <label>Class <select value={book.seatClass} onChange={e=>setBook({...book,seatClass:e.target.value})}><option>ECONOMY</option><option>BUSINESS</option></select></label><br/>
          <button disabled={!token}>Book</button>
        </form>
      </div>
      <div style={{border:'1px solid #ddd',borderRadius:12,padding:12}}>
        <h3>PNR</h3>
        <form onSubmit={findPNR}>
          <label>PNR <input value={pnr} onChange={e=>setPnr(e.target.value)}/></label>
          <button disabled={!token}>Find</button>
          <button type="button" onClick={cancelPNR} disabled={!token} style={{marginLeft:8}}>Cancel</button>
        </form>
        <pre style={{background:'#f7f7f7',padding:12,borderRadius:8}}>{result}</pre>
      </div>
    </section>
  </div>)
}