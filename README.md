# Overview

신용평가정보 리포트를 조회하고, 상세 조회 이력을 관리하는 풀스택 웹 애플리케이션입니다.

프론트엔드는 Next.js App Router 기반으로 구현했고, 백엔드는 Spring Boot 멀티모듈 구조로 `display-api`와 `internal-api`를 분리했습니다. 브라우저 클라이언트는 외부 공개 API 역할의 `display-api`만 호출하고, `display-api`는 내부 서비스 인증을 통해 `internal-api`를 호출합니다.

## 실행 방법

### 사전 준비

- Node.js 20.9 이상
- Java JDK 25
- 별도 DB/Redis/Docker는 필요하지 않습니다.
  - DB는 H2 file mode를 사용합니다.
  - Flyway migration/seed는 `app-internal-api` 실행 시 자동 수행됩니다.

### 1. Internal API 실행

```bash
cd frontend/backend
./gradlew :app-internal-api:bootRun
```

- 실행 포트: `8081`
- Swagger: `http://localhost:8081/swagger-ui/index.html`
- H2 Console: `http://localhost:8081/h2-console`

H2 Console 접속 정보:

```text
JDBC URL: jdbc:h2:file:./build/h2/internal-api;MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=1
User Name: sa
Password:
```

Internal API를 Swagger 등에서 직접 호출할 경우 서비스 인증 헤더가 필요합니다.

```text
X-Internal-Channel: PRODUCT_DISPLAY
X-Internal-Authorization: Bearer 9f0a4d4d-65b8-48fb-a9b2-e0415a9b5f6d
```

사용자 인증이 필요한 API는 추가로 JWT Access Token을 `Authorization` 헤더에 담아 호출해야 합니다.

```text
Authorization: Bearer {accessToken}
```

### 2. Display API 실행

새 터미널에서 실행합니다.

```bash
cd frontend/backend
./gradlew :app-display-api:bootRun
```

- 실행 포트: `8080`
- Swagger: `http://localhost:8080/swagger-ui/index.html`

Display API는 프론트엔드가 호출하는 외부 공개 API입니다. 내부 비즈니스 데이터는 `internal-api`를 호출하여 가져옵니다.

### 3. Frontend 실행

새 터미널에서 실행합니다.

```bash
cd frontend
npm install
DISPLAY_API_BASE_URL=http://localhost:8080 npm run dev
```

- 실행 URL: `http://localhost:3000`
- Next.js rewrite를 통해 `/api/*` 요청이 `display-api`의 `/api/*`로 전달됩니다.

### 테스트/검증 명령

```bash
cd frontend
npm run lint
npm run typecheck
```

```bash
cd frontend/backend
./gradlew test
```

## 테스트 계정

Flyway seed 데이터로 아래 계정이 생성됩니다.

| 권한 | 이메일 | 비밀번호 |
| --- | --- | --- |
| USER | `user@product.test` | `Password1!` |
| ADMIN | `admin@product.test` | `Password1!` |

현재 기능은 일반 사용자 기준으로 구성되어 있으며, 리포트 목록/상세/조회이력은 로그인한 사용자 본인 데이터만 조회되도록 제한했습니다.

## 기술 스택 및 선택 이유

### Frontend

| 기술 | 선택 이유 |
| --- | --- |
| Next.js 16 App Router | 라우팅 구조를 파일 시스템 기반으로 명확히 표현하고, 화면 단위 구성을 단순하게 유지하기 위해 선택했습니다. |
| TypeScript | API 응답, 검색 조건, 컴포넌트 props의 타입 안정성을 확보하기 위해 사용했습니다. |
| TanStack Query | 리포트 목록/상세/조회이력 같은 서버 상태의 캐싱, 로딩, 에러, 이전 데이터 유지 처리를 위해 사용했습니다. |
| Zustand | Access Token, 인증 상태처럼 클라이언트 메모리에서 관리할 전역 상태를 가볍게 다루기 위해 사용했습니다. |
| Axios | 요청 인터셉터와 401 응답 기반 Access Token 재발급 흐름을 명확하게 구성하기 위해 사용했습니다. |
| CSS Modules | 컴포넌트 단위 스타일 격리와 단순한 유지보수를 위해 사용했습니다. |

### Backend

| 기술 | 선택 이유 |
| --- | --- |
| Java JDK 25 | 최신 Java 환경에서 순수 Java 코드 기반의 도메인/애플리케이션 구조를 표현하기 위해 사용했습니다. |
| Spring Boot 3.5.x | Spring Security, MVC, JPA, 검증, 설정 바인딩 등 백엔드 과제 구현에 필요한 기능을 안정적으로 제공하기 때문에 선택했습니다. |
| Spring Security | Display API의 JWT 인증, Internal API의 서비스 인증/API 권한 검증을 구현하기 위해 사용했습니다. |
| JPA + QueryDSL | 도메인 기반 영속성 처리와 검색 조건 기반 동적 조회를 구현하기 위해 사용했습니다. |
| H2 Database | 별도 DB 설치 없이 5분 안에 실행 가능한 로컬 환경을 만들기 위해 사용했습니다. MySQL mode로 실제 RDB 사용 흐름에 가깝게 구성했습니다. |
| Flyway | DDL과 seed 데이터를 명시적으로 관리하고, `ddl-auto=validate` 전략으로 스키마 검증을 하기 위해 사용했습니다. |
| JWT + JJWT | Access Token/Refresh Token 기반 인증 구조를 직접 구현하기 위해 사용했습니다. |
| MapStruct | app 계층 DTO와 usecase result/command 간 변환을 명시적으로 분리하기 위해 사용했습니다. |
| HttpExchange + RestClientAdapter | Display API에서 Internal API 호출을 선언형 클라이언트로 표현하고, 동기 호출만 사용하는 현재 구조에서 Netty 의존을 제거하기 위해 사용했습니다. |
| Resilience4j CircuitBreaker | Internal API 장애가 Display API로 무제한 전파되지 않도록 차단하기 위해 적용했습니다. |
| springdoc-openapi | 두 실행 앱의 Swagger 문서를 자동 제공하기 위해 사용했습니다. |

Backend는 Spring Boot 옵션을 선택했습니다. Java/Spring 백엔드 개발자 관점에서 인증, JPA, Flyway, 멀티모듈, Swagger를 한 프로젝트 안에서 일관되게 보여주기 위함입니다.

Lombok은 사용하지 않았습니다. 실무에서는 생산성을 위해 사용할 수 있지만, 이번 프로젝트에서는 생성자, getter, 검증 흐름을 순수 Java 코드로 드러내는 것을 우선했습니다.

Docker Compose도 구성하지 않았습니다. 과제 실행자의 컨테이너 런타임 사용 가능 여부가 확실하지 않다고 보고, Node/Java만 있으면 실행 가능한 단일 로컬 실행 환경으로 맞췄습니다.

## 프로젝트 구조

```text
frontend
├─ app
│  ├─ login
│  ├─ signup
│  ├─ reports
│  │  └─ [reportId]
│  └─ mypage
│     └─ histories
├─ components
│  ├─ layout
│  └─ ui
├─ features
│  ├─ auth
│  ├─ reports
│  └─ histories
├─ lib
│  ├─ api
│  ├─ query
│  └─ routes
├─ stores
├─ types
└─ backend
   ├─ domain
   ├─ usecase
   ├─ adapter-outbound
   │  ├─ database-jpa
   │  └─ client-http
   ├─ adapter-inbound
   │  ├─ scheduler
   │  └─ messaging-kafka
   ├─ app-internal-api
   ├─ app-display-api
   ├─ app-worker
   └─ support
```

### Frontend 구조

- `app`: Next.js 라우팅 엔트리입니다.
- `components/ui`: 버튼, 입력, 셀렉트, 테이블, 페이지네이션 등 공통 UI 컴포넌트입니다.
- `components/layout`: Header, LNB, Shell 등 화면 레이아웃 컴포넌트입니다.
- `features/auth`: 로그인/회원가입 화면과 인증 UI입니다.
- `features/reports`: 리포트 목록, 검색, 정렬, 상세 화면입니다.
- `features/histories`: 마이페이지 조회이력 화면입니다.
- `lib/api`: Display API 호출 클라이언트와 인증 인터셉터입니다.
- `lib/query`: TanStack Query Provider와 queryKey 정의입니다.
- `stores`: Access Token과 인증 상태를 관리하는 Zustand store입니다.
- `types`: API 응답과 화면 상태에 사용하는 TypeScript 타입입니다.

### Backend 구조

- `domain`: 순수 도메인 모델, 값 객체, 도메인 enum, 검증/예외를 담당합니다. Spring/JPA 의존성을 두지 않았습니다.
- `usecase`: 비즈니스 흐름을 오케스트레이션하는 애플리케이션 계층입니다. 외부 의존은 port 인터페이스로만 표현합니다.
- `adapter-outbound:database-jpa`: JPA Entity, Repository 구현체, QueryDSL 조회, Flyway migration/seed를 담당합니다.
- `adapter-outbound:client-http`: Display API가 Internal API를 호출하기 위한 HTTP client adapter입니다.
- `app-internal-api`: 내부 API 실행 앱입니다. 서비스 인증과 기능별 JWT 사용자 인증을 처리하고 usecase를 조립합니다.
- `app-display-api`: 프론트엔드가 호출하는 외부 공개 API입니다. Internal API를 호출해 UI에 필요한 응답으로 제공합니다.
- `app-worker`: 비동기 작업 실행 앱을 위한 모듈입니다. 현재는 향후 Kafka consumer/scheduler 확장을 위한 껍데기만 구성했습니다.
- `adapter-inbound:scheduler`, `adapter-inbound:messaging-kafka`: 향후 스케줄러/메시지 진입점 구현을 위한 자리입니다.
- `support`: 공통 지원 코드와 테스트 fixture 확장을 위한 모듈입니다.

## 설계 흐름

전체적인 의존성 방향은 헥사고날 아키텍처를 따릅니다.

```text
app-* -> adapter-* -> usecase -> domain
```

다만 전통적인 MVC 앱의 읽기 쉬운 계층 구조도 함께 고려했습니다. 웹 컨트롤러를 별도 inbound adapter 모듈로 분리하지 않고, 실행 애플리케이션인 `app-display-api`, `app-internal-api` 안에 두었습니다. 각 app 모듈이 부트스트랩 애플리케이션이자 composition root 역할을 담당하도록 설계했습니다.

Internal API와 Display API는 다음 책임을 가집니다.

- Internal API
  - 내부망 API 역할
  - 서비스 인증 헤더로 접근 제어
  - 사용자 인증이 필요한 기능은 JWT Access Token 검증
  - 실제 비즈니스 usecase 실행
- Display API
  - 브라우저 클라이언트가 호출하는 외부 공개 API
  - Internal API를 호출하여 프론트 UI에 맞는 응답으로 변환
  - GraphQL BFF와 유사하게 화면 요구사항에 맞춘 aggregation 역할

## 인증/보안 구현

- Access Token은 응답 body로 내려주고, 프론트에서는 메모리 기반 Zustand store에 저장합니다.
- Refresh Token은 `HttpOnly` Cookie로 내려주며 프론트 JavaScript에서 직접 읽지 않습니다.
- Axios interceptor에서 401 응답을 감지하면 `/api/auth/reissue`를 호출하고, 실패했던 요청을 재시도합니다.
- 동시에 여러 요청이 401을 받는 경우 재발급 요청이 중복되지 않도록 하나의 promise를 공유합니다.
- 비밀번호는 BCrypt로 해싱합니다.
- 리포트 상세의 주민등록번호 등 민감 정보는 마스킹된 값만 응답합니다.
- 리포트 목록/상세/조회이력은 로그인한 사용자 본인 데이터만 조회되도록 member 기준 권한 검증을 적용했습니다.
- Internal API는 모든 요청에 서비스 인증을 요구하고, 기능별 사용자 인증이 필요한 API는 JWT를 추가로 검증합니다.

## 상태관리 및 데이터 패칭

서버 상태와 클라이언트 상태를 분리했습니다.

- 서버 상태: 리포트 목록, 리포트 상세, 조회 이력 목록
- 클라이언트 상태: Access Token, 로그인 상태, 사용자 이메일, UI 상태

TanStack Query 전략:

| 데이터 | queryKey | staleTime | gcTime |
| --- | --- | --- | --- |
| 리포트 목록 | `["reports", condition]` | 30초 | 5분 |
| 리포트 상세 | `["report", reportId]` | 30초 | 5분 |
| 조회 이력 | `["my-report-view-histories", condition]` | 10초 | 5분 |

검색 조건과 페이지 번호는 Zustand가 아니라 URL Query Parameter에 저장했습니다.

예시:

```text
/reports?keyword=은행&grade=3&issuedFrom=2026-01-01&issuedTo=2026-06-14&sort=ISSUED_AT_DESC&page=1&size=10
```

이 방식은 새로고침, 뒤로가기, URL 공유 시에도 동일한 목록 상태를 유지할 수 있다는 장점이 있습니다.

## API 명세

Swagger 문서:

| 앱 | URL |
| --- | --- |
| Display API | `http://localhost:8080/swagger-ui/index.html` |
| Internal API | `http://localhost:8081/swagger-ui/index.html` |

### Display API

| Method | Path | 인증 | 설명 |
| --- | --- | --- | --- |
| POST | `/api/auth/signup` | 없음 | 회원가입 |
| POST | `/api/auth/login` | 없음 | 로그인, Access Token 응답 및 Refresh Token Cookie 저장 |
| POST | `/api/auth/reissue` | Refresh Token Cookie | Access Token 재발급 |
| POST | `/api/auth/logout` | Bearer Token | 로그아웃 및 Refresh Token 폐기 |
| GET | `/api/reports` | Bearer Token | 신용리포트 목록 조회 |
| GET | `/api/reports/{reportId}` | Bearer Token | 신용리포트 상세 조회 및 조회 이력 기록 |
| GET | `/api/me/report-view-histories` | Bearer Token | 내 리포트 조회 이력 조회 |

리포트 목록 query parameter:

| 이름 | 설명 |
| --- | --- |
| `keyword` | 리포트 제목 또는 발급기관명 검색어 |
| `grade` | 신용등급, 1~10 |
| `issuedFrom` | 발급일 시작일, `yyyy-MM-dd` |
| `issuedTo` | 발급일 종료일, `yyyy-MM-dd` |
| `sort` | `ISSUED_AT_ASC`, `ISSUED_AT_DESC`, `CREDIT_SCORE_ASC`, `CREDIT_SCORE_DESC` |
| `page` | 페이지 번호, 1부터 시작 |
| `size` | 페이지 크기, 기본 10 |

### Internal API

Internal API는 직접 브라우저에서 호출하는 API가 아닙니다. 직접 테스트할 경우 아래 서비스 인증 헤더가 필요합니다.

```text
X-Internal-Channel: PRODUCT_DISPLAY
X-Internal-Authorization: Bearer 9f0a4d4d-65b8-48fb-a9b2-e0415a9b5f6d
```

| Method | Path | 인증 | 설명 |
| --- | --- | --- | --- |
| POST | `/auth/signup` | 서비스 인증 | 회원가입 |
| POST | `/auth/login` | 서비스 인증 | 로그인 |
| POST | `/auth/reissue` | 서비스 인증 | Access Token 재발급 |
| POST | `/auth/logout` | 서비스 인증 + Bearer Token | 로그아웃 |
| GET | `/reports` | 서비스 인증 + Bearer Token | 본인 신용리포트 목록 조회 |
| GET | `/reports/{reportId}` | 서비스 인증 + Bearer Token | 본인 신용리포트 상세 조회 |
| POST | `/report-view-histories` | 서비스 인증 + Bearer Token | 리포트 조회 이력 기록 |
| GET | `/members/{memberId}/report-view-histories` | 서비스 인증 + Bearer Token | 특정 회원 조회 이력 조회, 본인만 가능 |

## 구현하면서 고민했던 점 / 트레이드오프

### 1. 헥사고날 아키텍처와 MVC 가독성 사이의 균형

순수 헥사고날 구조를 엄격하게 적용하면 웹 컨트롤러까지 inbound adapter로 분리할 수 있습니다. 하지만 이번 프로젝트에서는 실행 앱이 composition root이자 HTTP 진입점이라는 점을 더 명확히 보여주기 위해 컨트롤러를 `app-*` 모듈에 두었습니다.

대신 `domain`과 `usecase`는 외부 기술에 의존하지 않도록 유지했고, JPA/HTTP client 같은 기술 구현은 adapter로 분리했습니다.

### 2. Display API와 Internal API 분리

프론트엔드가 Internal API를 직접 호출하지 못하게 하고, Display API를 BFF처럼 두었습니다. 이 구조는 실제 서비스의 외부망/내부망 분리를 표현하기 좋지만, 로컬 실행 시 두 개의 Spring Boot 앱을 함께 띄워야 하는 복잡도가 있습니다.

### 3. Refresh Token 저장소

초기 설계에서는 Redis도 고려했지만, 컨테이너 없이 H2처럼 순수하게 실행 가능한 Redis 대체 구성이 명확하지 않았습니다. 그래서 예제 프로젝트의 실행 편의성을 위해 Refresh Token은 H2/JPA로 관리했습니다.

### 4. WebClient 대신 HttpExchange + RestClientAdapter

Display API의 Internal API 호출은 현재 모두 동기 호출입니다. 비동기/논블로킹이 필요한 요구사항이 없는데 WebClient를 사용하면 Netty 관련 런타임 경고와 불필요한 의존성이 생깁니다. 따라서 선언적인 `HttpExchange` 인터페이스와 `RestClientAdapter`로 변경했습니다.

Internal API 장애 전파를 줄이기 위해 Resilience4j CircuitBreaker도 함께 적용했습니다. 단, 401/403 같은 사용자 인증 실패는 장애로 기록하지 않고, 5xx와 연결 실패를 장애로 판단하도록 조정했습니다.

### 5. 신용리포트 도메인 지식 부족

신용평가 리포트에 대한 상세 도메인 지식은 제한적이었습니다. 그래서 기본 요구사항인 신용점수, 등급, 발급기관, 발급일 외에 화면과 모델의 밀도를 높이기 위해 아래 지표를 추가했습니다.

- 총 대출 잔액
- 카드 한도 사용률
- 최근 1년 연체 건수

실제 서비스라면 신용평가 정책, 위험 등급 산정 기준, 금융기관별 리포트 스키마를 추가로 분석한 뒤 모델을 확장해야 합니다.

### 6. 토큰 저장 위치

Access Token은 localStorage에 저장하지 않고 메모리에 보관했습니다. XSS 노출 위험을 낮추는 장점이 있지만, 새로고침 시 Access Token이 사라져 Refresh Token Cookie 기반 재발급 흐름이 필요합니다.

Refresh Token은 HttpOnly Cookie로 관리하여 JavaScript에서 직접 접근하지 못하게 했습니다. 로컬 개발 편의를 위해 `secure=false`, `sameSite=Lax`로 설정했습니다.

## 회고

### 컴포넌트 설계 및 재사용성

잘된 점:

- 공통 UI 컴포넌트와 도메인 컴포넌트를 분리했습니다.
- 리포트 목록과 조회이력 화면은 테이블, 페이지네이션, 상태 화면 패턴을 재사용합니다.
- 검색 조건과 페이지 번호를 URL Query Parameter로 관리해 화면 상태가 라우팅과 자연스럽게 연결됩니다.
- 폴더 구조를 `app`, `components`, `features`, `lib`, `stores`, `types`로 나누어 관심사를 분리했습니다.

부족한 점:

- 테이블 컬럼 정의를 완전히 범용화하지는 않았습니다.
- 디자인 시스템 수준의 variant/size 체계는 최소 범위로만 구성했습니다.

### 인증 · 보안 구현

잘된 점:

- JWT Access/Refresh Token 전략을 분리했습니다.
- Refresh Token을 HttpOnly Cookie로 관리했습니다.
- 비밀번호 BCrypt 해싱을 적용했습니다.
- 민감정보 마스킹을 적용했습니다.
- 리포트 조회 시 member 기준 본인 데이터 검증을 적용했습니다.
- Internal API에 서비스 인증과 사용자 인증을 분리 적용했습니다.

부족한 점:

- CSRF 방어는 SameSite Cookie와 API 구조 중심으로만 고려했고, 별도 CSRF token 방식은 구현하지 않았습니다.
- Next.js Middleware 기반 라우트 가드는 구현하지 않았고, API 401 처리와 클라이언트 상태 기반 흐름에 집중했습니다.

### 상태관리 및 데이터 패칭

잘된 점:

- TanStack Query의 `staleTime`, `gcTime`, `queryKey`를 데이터 성격별로 나누었습니다.
- 서버 상태와 클라이언트 인증 상태를 분리했습니다.
- 목록 페이지에서 `keepPreviousData`를 사용해 페이지 이동 시 화면 흔들림을 줄였습니다.
- 로딩/에러/빈 상태 UI를 공통 상태 컴포넌트로 처리했습니다.

부족한 점:

- 리포트 상세 조회 후 조회이력 query invalidation은 별도로 구현하지 못했습니다.
- 조회/목록 중심 서비스라 Optimistic Update가 필요한 mutation은 거의 없었고, 별도 낙관적 업데이트 전략은 적용하지 않았습니다.

### 코드 품질 · 문서화

잘된 점:

- TypeScript `any` 사용을 최소화했습니다.
- Java domain/usecase/adapter/app 계층의 의존성 방향을 분리했습니다.
- DTO가 domain model을 직접 노출하지 않도록 request/response 변환 계층을 두었습니다.
- 커밋 메시지는 `frontend : ...`, `backend : ...`, `backend(refactor) : ...`, `backend(fix) : ...` 패턴으로 일관되게 관리했습니다.

부족한 점:

- 모든 모듈에 동일한 수준의 테스트 커버리지를 확보하지는 못했습니다.
- README와 운영 문서는 과제 제출용 수준으로 작성했으며, 실제 운영 환경 문서까지는 확장하지 않았습니다.

## 시간 부족으로 구현하지 못한 부분과 이유

| 미구현/제한 사항 | 이유 |
| --- | --- |
| Kafka consumer / scheduler 실제 구현 | 현재 기획상 비동기 처리나 배치로 흡수해야 할 명확한 비즈니스 트랜잭션이 없어 모듈 껍데기만 구성했습니다. |
| app-worker 실제 작업 | 비동기 이벤트, 스케줄 잡 요구사항이 없어 실행 앱 구조만 마련했습니다. |
| Next.js Middleware 기반 라우트 보호 | Access Token을 메모리에 저장하는 전략과 HttpOnly Refresh Token 구조상 서버 미들웨어에서 인증 상태를 직접 판별하기 애매해, 클라이언트 인터셉터와 API 인증 실패 처리에 집중했습니다. |
| CSRF token 방식 | 로컬 과제 범위에서는 SameSite Cookie와 JSON API 구조로 1차 대응하고, 별도 CSRF token 발급/검증은 제외했습니다. |
| E2E 테스트 | FE/BE/API 통합 시나리오를 Playwright 등으로 자동화하지 못했습니다. 대신 lint, typecheck, Gradle test로 기본 검증했습니다. |
| 운영 환경 설정 분리 | 예제 프로젝트 실행 편의성을 위해 API Key/JWT Secret을 yml에 직접 두었습니다. 실제 운영에서는 환경변수나 Secret Manager로 분리해야 합니다. |
| 정교한 신용평가 도메인 정책 | 실제 신용평가 산식과 기관별 정책 자료가 부족하여 화면 표현에 필요한 수준의 모델로 제한했습니다. |

## 주요 화면

- `/login`: 로그인
- `/signup`: 회원가입
- `/reports?page=1`: 신용리포트 목록
- `/reports/{reportId}`: 신용리포트 상세
- `/mypage/histories?page=1`: 내 조회 이력

## 기타 참고

- DB schema는 `frontend/backend/adapter-outbound/database-jpa/flyway/migration`에 있습니다.
- Seed 데이터는 `frontend/backend/adapter-outbound/database-jpa/flyway/seed`에 있습니다.
- Frontend mock 데이터는 `frontend/lib/api/mockReports.ts`에 남겨두었습니다.
- 기본 DB 파일은 `frontend/backend/build/h2/internal-api` 경로에 생성됩니다.
