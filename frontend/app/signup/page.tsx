'use client';
import Link from 'next/link';
import {FormEvent,useState} from 'react';
import {signup} from '@/lib/api';
import './signup.css';

export default function SignupPage(){
 const [error,setError]=useState('');const [loading,setLoading]=useState(false);const [completed,setCompleted]=useState<{name:string;email:string}|null>(null);
 async function submit(event:FormEvent<HTMLFormElement>){event.preventDefault();setError('');const data=new FormData(event.currentTarget);const password=String(data.get('password')),passwordConfirm=String(data.get('passwordConfirm'));if(password!==passwordConfirm){setError('비밀번호 확인이 일치하지 않습니다.');return}setLoading(true);try{const member=await signup({name:String(data.get('name')),email:String(data.get('email')),password});setCompleted(member)}catch(e){setError(e instanceof Error?e.message:'회원가입에 실패했습니다.')}finally{setLoading(false)}}
 if(completed)return <section className="signup-page signup-complete"><div className="success">✓</div><p className="eyebrow">WELCOME TO HALO</p><h1>가입이 완료되었습니다.</h1><p><strong>{completed.name}</strong>님, 반갑습니다.<br/>{completed.email} 계정이 생성되었습니다.</p><Link className="primary" href="/">쇼핑 시작하기</Link></section>;
 return <section className="signup-page"><div className="signup-intro"><p className="eyebrow">JOIN HALO SHOP</p><h1>좋은 물건을 만나는<br/>새로운 시작.</h1><p>회원이 되어 HALO SHOP의 새로운 셀렉션을 만나보세요.</p></div><form className="signup-form" onSubmit={submit}><h2>회원가입</h2><label>이름<input name="name" required minLength={2} maxLength={100} autoComplete="name" placeholder="홍길동"/></label><label>이메일<input name="email" type="email" required maxLength={200} autoComplete="email" placeholder="hello@example.com"/></label><label>비밀번호<input name="password" type="password" required minLength={8} maxLength={72} pattern="(?=.*[A-Za-z])(?=.*\d).+" autoComplete="new-password" placeholder="영문과 숫자를 포함한 8자 이상"/></label><label>비밀번호 확인<input name="passwordConfirm" type="password" required minLength={8} maxLength={72} autoComplete="new-password"/></label>{error&&<p className="error signup-error">{error}</p>}<button className="primary full" disabled={loading}>{loading?'가입 처리 중...':'가입하기'}</button><p className="signup-terms">가입하면 HALO SHOP의 이용약관과 개인정보 처리방침에 동의한 것으로 간주합니다.</p></form></section>
}
