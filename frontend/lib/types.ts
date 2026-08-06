export type Product={id:number;name:string;description:string;price:number;stock:number;category:string;imageUrl:string};
export type CartItem={product:Product;quantity:number};
export type OrderItem={id:number;productId:number;productName:string;price:number;quantity:number};
export type Order={orderNumber:string;customerName:string;email:string;address:string;status:string;totalAmount:number;createdAt:string;items:OrderItem[]};
