# HALO SHOP

Next.js + Spring Boot + PostgreSQL로 만든 쇼핑몰 MVP입니다. 상품 검색/필터, 상품 상세, 로컬 장바구니, 주문 생성과 주문 조회를 지원합니다. 상세 구현 범위는 [plan.md](./plan.md)에 정리되어 있습니다.

## 가장 빠른 실행 방법

Docker Desktop을 설치한 뒤 저장소 루트에서 실행합니다.

```bash
cp .env.example .env
docker compose up --build
```

- 쇼핑몰: http://localhost:3000
- REST API: http://localhost:8080/api
- PostgreSQL: localhost:5432

종료는 `docker compose down`, DB 데이터까지 초기화하려면 `docker compose down -v`를 사용합니다.

## 개별 개발 실행

요구 사항: Node.js 20+, Java 11, Maven 3.9+, PostgreSQL 15+

```bash
# backend
cd backend
DB_URL=jdbc:postgresql://localhost:5432/haloshop \
DB_USERNAME=halo DB_PASSWORD=halo mvn spring-boot:run

# frontend (다른 터미널)
cd frontend
npm install
npm run dev
```

프론트 API 주소는 `NEXT_PUBLIC_API_URL` 환경 변수로 변경할 수 있으며 기본값은 `http://localhost:8080/api`입니다.

## 주요 API 예시

```bash
curl http://localhost:8080/api/products

curl -X POST http://localhost:8080/api/orders \
  -H 'Content-Type: application/json' \
  -d '{"customerName":"홍길동","email":"hello@example.com","address":"서울시 중구","items":[{"productId":1,"quantity":1}]}'
```

## 테스트와 빌드

```bash
cd backend && mvn test
cd frontend && npm run build
```

개발 편의를 위해 JPA `ddl-auto: update`와 샘플 데이터 시딩을 사용합니다. 운영 전에는 Flyway 마이그레이션, 인증/인가, 실제 결제 연동, 비밀정보 관리, 이미지 스토리지 구성이 필요합니다.
