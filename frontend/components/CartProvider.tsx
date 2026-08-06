'use client';
import {createContext,useContext,useEffect,useMemo,useState} from 'react';
import {CartItem,Product} from '@/lib/types';

type CartContextValue={items:CartItem[];count:number;total:number;add:(p:Product)=>void;update:(id:number,q:number)=>void;remove:(id:number)=>void;clear:()=>void};
const CartContext=createContext<CartContextValue|null>(null);
export function CartProvider({children}:{children:React.ReactNode}){
 const [items,setItems]=useState<CartItem[]>([]); const [ready,setReady]=useState(false);
 useEffect(()=>{try{setItems(JSON.parse(localStorage.getItem('halo-cart')??'[]'));}catch{} setReady(true);},[]);
 useEffect(()=>{if(ready)localStorage.setItem('halo-cart',JSON.stringify(items));},[items,ready]);
 const value=useMemo(()=>({items,count:items.reduce((s,x)=>s+x.quantity,0),total:items.reduce((s,x)=>s+x.product.price*x.quantity,0),
  add:(p:Product)=>setItems(xs=>{const found=xs.find(x=>x.product.id===p.id);return found?xs.map(x=>x.product.id===p.id?{...x,quantity:Math.min(x.quantity+1,p.stock)}:x):[...xs,{product:p,quantity:1}]}),
  update:(id:number,q:number)=>setItems(xs=>xs.map(x=>x.product.id===id?{...x,quantity:Math.max(1,Math.min(q,x.product.stock))}:x)),
  remove:(id:number)=>setItems(xs=>xs.filter(x=>x.product.id!==id)),clear:()=>setItems([])}),[items]);
 return <CartContext.Provider value={value}>{children}</CartContext.Provider>;
}
export function useCart(){const value=useContext(CartContext);if(!value)throw new Error('CartProvider가 필요합니다.');return value;}
