# Halo Shop 구현 계획

## 1. 목표

Next.js 프론트엔드, Spring Boot REST API, PostgreSQL 데이터베이스로 구성된 쇼핑몰 MVP를 만든다. Docker Compose 하나로 전체 서비스를 실행할 수 있고, 상품 탐색부터 장바구니와 주문 완료까지의 구매 흐름을 제공한다.

## 2. 기술 스택

| 영역 | 기술 | 역할 |
| --- | --- | --- |
| Frontend | Next.js 14, TypeScript, App Router | 상품 목록/상세, 장바구니, 주문 UI |
| Backend | Spring Boot 2.7, Java 11, Spring Data JPA, Validation | REST API, 비즈니스 로직, 트랜잭션 |
| Database | PostgreSQL 15 | 상품, 주문, 주문 항목 영속화 |
| Infra | Docker, Docker Compose | 개발/실행 환경 표준화 |

## 3. MVP 구현 요소

- 상품: 목록 조회, 카테고리/검색어 필터, 상세 조회, 재고/가격 표시
- 장바구니: 브라우저 로컬 저장, 수량 변경, 삭제, 합계 계산
- 주문: 주문자 정보 입력, 서버 가격 재검증, 재고 차감, 주문번호 발급
- 주문 확인: 주문번호로 주문 상태와 항목 조회
- 공통: API 오류 응답, 입력값 검증, CORS, 반응형 UI, 로딩/빈 상태
- 데이터: 개발용 샘플 상품 자동 등록

## 4. 데이터 모델

- `products`: id, name, description, price, stock, category, image_url, created_at
- `orders`: id, order_number, customer_name, email, address, status, total_amount, created_at
- `order_items`: id, order_id, product_id, product_name, price, quantity

주문 시 상품명과 가격을 주문 항목에 스냅샷으로 저장한다. 상품 가격이 이후 변경되어도 과거 주문 금액은 유지된다.

## 5. API

| Method | Endpoint | 설명 |
| --- | --- | --- |
| GET | `/api/products?search=&category=` | 상품 목록/필터 조회 |
| GET | `/api/products/{id}` | 상품 상세 조회 |
| POST | `/api/orders` | 주문 생성 및 재고 차감 |
| GET | `/api/orders/{orderNumber}` | 주문 조회 |
| GET | `/api/health` | 백엔드 상태 확인 |

## 6. 디렉터리 구조

```text
halo/
├── frontend/           # Next.js
├── backend/            # Spring Boot
├── docker-compose.yml  # 전체 서비스 실행
├── .env.example
└── README.md
```

## 7. 구현 순서 및 완료 기준

1. 백엔드 도메인/DB/API 구현
2. 상품, 장바구니, 주문 프론트 구현
3. Docker 이미지와 Compose 연결
4. 단위 테스트와 프로덕션 빌드 검증

완료 기준은 `docker compose up --build` 후 `http://localhost:3000`에서 상품을 장바구니에 넣고 주문한 뒤 주문번호로 결과를 확인할 수 있는 것이다.

## 8. 후속 확장

- JWT 회원가입/로그인, 회원별 주문 내역
- 관리자 상품/재고/주문 관리
- 결제사 연동 및 결제 웹훅
- 쿠폰, 배송비, 리뷰, 찜 목록
- Redis 장바구니/캐시, 이미지 스토리지, 검색 엔진
- Flyway 스키마 마이그레이션, CI/CD, 모니터링
