'use client';
import Image from 'next/image';import Link from 'next/link';import {Product} from '@/lib/types';import {useCart} from './CartProvider';
export const won=(n:number)=>new Intl.NumberFormat('ko-KR').format(n)+'원';
export default function ProductCard({product}:{product:Product}){const {add}=useCart();return <article className="product-card"><Link href={`/products/${product.id}`}><div className="image-wrap"><Image src={product.imageUrl} alt={product.name} fill sizes="(max-width:700px) 50vw, 25vw"/></div><p className="eyebrow">{product.category}</p><h3>{product.name}</h3><p className="price">{won(product.price)}</p></Link><button disabled={!product.stock} onClick={()=>add(product)}>{product.stock?'장바구니 담기':'품절'}</button></article>}
