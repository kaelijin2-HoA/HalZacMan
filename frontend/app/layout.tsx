import type {Metadata} from 'next';import './globals.css';import {CartProvider} from '@/components/CartProvider';import Header from '@/components/Header';
export const metadata:Metadata={title:'HALO SHOP',description:'일상에 빛을 더하는 큐레이션 스토어'};
export default function RootLayout({children}:{children:React.ReactNode}){return <html lang="ko"><body><CartProvider><Header/><main>{children}</main><footer>© 2026 HALO SHOP · Everyday, considered.</footer></CartProvider></body></html>}
