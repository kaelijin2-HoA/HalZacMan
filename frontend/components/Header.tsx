'use client';
import Link from 'next/link'; import {useCart} from './CartProvider'; import ThemeToggle from './ThemeToggle';
export default function Header(){const {count}=useCart();return <header className="header"><Link className="logo" href="/">HALO<span>SHOP</span></Link><nav><Link href="/">상품</Link><Link href="/orders">주문조회</Link><Link href="/signup">회원가입</Link><Link className="cart-link" href="/cart">장바구니 <b>{count}</b></Link><ThemeToggle/></nav></header>}
