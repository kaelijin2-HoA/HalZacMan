'use client';
import {useMemo,useState} from 'react';
const weekdays=['일','월','화','수','목','금','토'];
const sameDay=(a:Date,b:Date)=>a.getFullYear()===b.getFullYear()&&a.getMonth()===b.getMonth()&&a.getDate()===b.getDate();
export default function Calendar(){
 const today=useMemo(()=>new Date(),[]);const [month,setMonth]=useState(()=>new Date(today.getFullYear(),today.getMonth(),1));const [selected,setSelected]=useState(today);
 const dates=useMemo(()=>{const y=month.getFullYear(),m=month.getMonth(),first=new Date(y,m,1).getDay(),last=new Date(y,m+1,0).getDate(),prev=new Date(y,m,0).getDate();return Array.from({length:42},(_,i)=>{const day=i-first+1;if(day<1)return new Date(y,m-1,prev+day);if(day>last)return new Date(y,m+1,day-last);return new Date(y,m,day)})},[month]);
 const move=(amount:number)=>setMonth(x=>new Date(x.getFullYear(),x.getMonth()+amount,1));
 const goToday=()=>{setMonth(new Date(today.getFullYear(),today.getMonth(),1));setSelected(today)};
 const label=new Intl.DateTimeFormat('ko-KR',{year:'numeric',month:'long',day:'numeric',weekday:'long'}).format(selected);
 return <section className="calendar" aria-label="주문 날짜 달력"><div className="calendar-head"><div><p className="eyebrow">ORDER CALENDAR</p><h2>{month.getFullYear()}년 {month.getMonth()+1}월</h2></div><div className="calendar-controls"><button type="button" onClick={()=>move(-1)} aria-label="이전 달">‹</button><button type="button" className="today-button" onClick={goToday}>오늘</button><button type="button" onClick={()=>move(1)} aria-label="다음 달">›</button></div></div><div className="calendar-grid calendar-weekdays">{weekdays.map(day=><span key={day}>{day}</span>)}</div><div className="calendar-grid">{dates.map(date=>{const outside=date.getMonth()!==month.getMonth(),chosen=sameDay(date,selected),isToday=sameDay(date,today);return <button type="button" key={date.toISOString()} className={`${outside?'outside':''} ${chosen?'selected':''} ${isToday?'today':''}`} onClick={()=>{setSelected(date);if(outside)setMonth(new Date(date.getFullYear(),date.getMonth(),1))}} aria-pressed={chosen} aria-label={new Intl.DateTimeFormat('ko-KR',{dateStyle:'long'}).format(date)}>{date.getDate()}</button>})}</div><p className="selected-date">선택한 날짜 <strong>{label}</strong></p></section>
}
