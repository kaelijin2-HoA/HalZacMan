import {Order,Product} from './types';
const API=process.env.NEXT_PUBLIC_API_URL ?? 'http://localhost:8080/api';

async function request<T>(path:string,init?:RequestInit):Promise<T>{
 const response=await fetch(`${API}${path}`,{...init,headers:{'Content-Type':'application/json',...init?.headers},cache:'no-store'});
 if(!response.ok){const error=await response.json().catch(()=>({message:'요청 처리에 실패했습니다.'}));throw new Error(error.message ?? '요청 처리에 실패했습니다.');}
 return response.json();
}
export const getProducts=(search='',category='')=>request<Product[]>(`/products?search=${encodeURIComponent(search)}&category=${encodeURIComponent(category)}`);
export const getProduct=(id:string)=>request<Product>(`/products/${id}`);
export const createOrder=(body:object)=>request<Order>('/orders',{method:'POST',body:JSON.stringify(body)});
export const getOrder=(number:string)=>request<Order>(`/orders/${encodeURIComponent(number)}`);
export const signup=(body:{name:string;email:string;password:string})=>request<{id:number;name:string;email:string;createdAt:string}>('/members/signup',{method:'POST',body:JSON.stringify(body)});
