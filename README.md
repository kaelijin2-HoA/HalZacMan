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

EnterpriseDB 설치 프로그램으로 PostgreSQL 15를 설치했다면 먼저 macOS에서 서버를 시작합니다.

```bash
sudo launchctl kickstart -k system/postgresql-15
/Library/PostgreSQL/15/bin/pg_isready -h 127.0.0.1 -p 5432
```

`accepting connections`가 출력되어야 한다. 백엔드의 로컬 기본 접속값은 다음과 같다.

- 호스트: `127.0.0.1`
- 포트: `5432`
- 데이터베이스: `postgres`
- 사용자: `postgres`
- 비밀번호: PostgreSQL 설치 과정에서 직접 지정한 비밀번호

DBeaver의 연결 설정에도 위 값을 동일하게 입력한다. 설치 시 지정한 비밀번호가 `postgres`가 아니라면 백엔드를 실행할 때 반드시 `DB_PASSWORD`로 전달한다.

백엔드 폴더의 로컬 설정 파일을 사용하면 IDE에서도 별도의 환경 변수 설정 없이 실행할 수 있다. `.env`와 `.env.local` 파일명을 모두 지원한다.

```bash
cd backend
cp .env.local.example .env.local
```

생성된 `.env.local`의 `DB_PASSWORD`를 PostgreSQL 설치 시 지정한 실제 비밀번호로 변경한다. `.env.local`은 Git에 커밋되지 않는다.

```bash
# backend
cd backend
DB_URL=jdbc:postgresql://127.0.0.1:5432/postgres \
DB_USERNAME=postgres DB_PASSWORD='설치할_때_지정한_비밀번호' mvn spring-boot:run

# frontend (다른 터미널)
cd frontend
npm install
npm run dev
```

프론트 API 주소는 `NEXT_PUBLIC_API_URL` 환경 변수로 변경할 수 있으며 기본값은 `http://localhost:8080/api`입니다.

프론트가 3001 포트에서 실행되는 경우도 기본 CORS 허용 목록에 포함되어 있다. 다른 프론트 주소를 사용하면 백엔드 `.env`에 쉼표로 구분해 지정한다.

```properties
FRONTEND_URLS=http://localhost:3000,http://localhost:3001
```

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
