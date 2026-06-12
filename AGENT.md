# Product 개발 계획서

## 1. Product 목표 요약

이 Product는 신용평가정보 리포트를 조회하고, 리포트 상세 조회 이력을 관리하는 풀스택 웹 애플리케이션이다.

프론트엔드는 Next.js App Router 기반으로 구현하며, 외부망에 공개되는 `display-api-app`만 호출한다. 
백엔드는 Spring Boot 기반 멀티모듈 구조로 구성하고, `display-api-app`과 `internal-api-app`을 각각 독립 실행 애플리케이션으로 운영한다. 
두 애플리케이션은 각각 Swagger 문서를 제공한다.

Product의 핵심 설계기반은 다음 세 가지다.

- 컴포넌트 설계 및 재사용성
- JWT 기반 인증/보안 구현
- TanStack Query 기반 서버 상태관리와 URL Query Parameter 기반 검색 상태 유지

## 2. 설계 기준

### 2.1 개발자 스타일 반영

백엔드 설계와 구현은 Java/Spring 백엔드 개발자 관점에서 읽기 쉽고 확장 가능한 구조를 우선한다.

- 멀티모듈 기반 클린 아키텍처/헥사고날 아키텍처 스타일을 적용한다.
- `domain`, `core`, `adapter`, `*-app` 계층의 책임을 명확히 분리한다.
- 도메인 모델은 단순 데이터 컨테이너가 아니라 규칙과 행위를 가진 풍부한 모델로 구성한다.
- 공통된 도메인 개념은 Value Object, Enum, Policy 객체로 추상화한다.
- 코드는 신문을 읽듯 위에서 아래로 흐름이 보이도록 구성한다.
- 불필요한 함수형 인터페이스, 과한 람다, 복잡한 체이닝은 피한다.
- 프론트엔드는 Next.js를 사용하되, 백엔드 API 계약과 인증 흐름이 명확히 드러나도록 설계한다.

### 2.2 기획 요구사항 반영

핵심 기능은 다음과 같다.

- 이메일/비밀번호 기반 회원가입
- 이메일 형식 검증
- 비밀번호 정책 검증
- 로그인
- Access Token 만료 시 Refresh Token 기반 자동 재발급
- 인증되지 않은 사용자의 로그인 페이지 리다이렉트
- 신용평가정보 리포트 목록 조회
- 리포트 제목 또는 발급기관명 기반 검색
- 신용등급 필터
- 발급일 기간 필터
- 발급일/신용점수 기준 오름차순/내림차순 정렬
- 페이지당 10건 페이징
- 새로고침 시 검색 조건과 페이지 유지
- 리포트 상세 조회
- 신용점수 숫자 및 그래프 표현
- 신용등급, 발급기관, 발급일자 표현
- 추가 신용지표로 총 대출 잔액, 카드 한도 사용률, 최근 1년 연체 건수를 표현
- 주민등록번호 등 민감정보 마스킹
- 상세 조회 시 조회 이력 기록
- 마이페이지 조회 이력 목록 최신순 조회
- 조회 이력은 리포트 ID 중복 제거 없이 시간순으로 모두 기록

## 3. 프론트엔드 설계 및 개발 계획

### 3.1 기술 스택

- Next.js 16 App Router
- TypeScript
- TanStack Query
- Zustand
- Axios 또는 Fetch 기반 API Client
- CSS Modules, Tailwind CSS, 또는 Product 선택 스타일링 도구

### 3.2 프론트엔드 책임

프론트엔드는 `display-api-app`만 호출한다. `internal-api-app`은 내부망 API로 간주하며, Next.js 클라이언트에서 직접 호출하지 않는다.

프론트엔드의 주요 책임은 다음과 같다.

- 인증 화면 제공
- 로그인 상태에 따른 라우팅 제어
- Access Token 만료 시 자동 재발급
- 검색 조건을 URL Query Parameter로 유지
- 서버 상태를 TanStack Query로 조회 및 캐싱
- 클라이언트 UI 상태를 Zustand로 관리
- 리포트 목록/상세/조회이력 화면 제공
- 로딩/에러/빈 상태 UI 제공

### 3.3 폴더 구조 계획

```text
frontend
├─ app
│  ├─ login
│  ├─ signup
│  ├─ reports
│  │  └─ [reportId]
│  ├─ mypage
│  │  └─ histories
│  └─ layout.tsx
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
└─ types
```

### 3.4 컴포넌트 설계

공통 UI 컴포넌트와 도메인 컴포넌트를 분리한다.

공통 UI 컴포넌트 후보:

- `Button`
- `Input`
- `Select`
- `DateRangePicker`
- `Pagination`
- `Table`
- `Badge`
- `Modal`
- `EmptyState`
- `ErrorState`
- `LoadingState`

도메인 컴포넌트 후보:

- `ReportSearchForm`
- `ReportSortSelect`
- `ReportTable`
- `ReportHistoryTable`
- `CreditGradeBadge`
- `CreditScoreGraph`
- `CreditMetricPanel`
- `ReportDetailSummary`
- `MaskedPersonalInfo`

목록 페이지와 조회이력 페이지는 동일한 테이블/페이징 패턴을 재사용한다. 조회이력 페이지는 리포트 목록과 유사하지만 조회일시 컬럼이 추가될 수 있으므로, 테이블 컴포넌트는 컬럼 정의를 주입받는 방식으로 설계한다.

### 3.5 상태관리 계획

서버 상태와 클라이언트 상태를 명확히 분리한다.

서버 상태:

- 리포트 목록
- 리포트 상세
- 조회 이력 목록
- 로그인 사용자 정보

서버 상태는 TanStack Query로 관리한다.

클라이언트 상태:

- 모바일 LNB 열림/닫힘
- Header 사용자 메뉴 열림/닫힘
- 일시적인 UI 선택 상태
- 메모리 기반 Access Token 저장 상태

클라이언트 상태는 Zustand로 관리한다.

검색 조건과 페이지 번호:

- `keyword`
- `grade`
- `issuedFrom`
- `issuedTo`
- `sort`
- `page`
- `size`

위 값은 Zustand가 아니라 URL Query Parameter에 저장한다.

예시:

```text
/reports?keyword=bank&grade=3&issuedFrom=2026-01-01&issuedTo=2026-06-12&sort=ISSUED_AT_DESC&page=1
```

### 3.6 TanStack Query 전략

리포트 목록:

```text
queryKey: ['reports', searchCondition]
staleTime: 30초
gcTime: 5분
```

리포트 상세:

```text
queryKey: ['report', reportId]
staleTime: 30초
gcTime: 5분
```

조회 이력:

```text
queryKey: ['my-report-view-histories', pageCondition]
staleTime: 10초
gcTime: 5분
```

상세 조회 성공 후 조회 이력이 변경되므로 `my-report-view-histories` 쿼리를 invalidation한다.

검색 조건 변경 시에는 `page=1`로 초기화한다. 페이지 이동 시에는 검색 조건을 유지한다.

### 3.7 인증/보안 프론트 전략

Access Token:

- 메모리 또는 Zustand store에 저장한다.
- API 요청 시 `Authorization: Bearer {accessToken}` 헤더로 전송한다.
- `localStorage` 저장은 XSS 위험 때문에 피한다.

Refresh Token:

- 서버가 `HttpOnly`, `Secure`, `SameSite` 속성을 가진 Cookie로 내려준다.
- 프론트 JavaScript에서 직접 읽지 않는다.
- 재발급 요청 시 Cookie가 자동으로 포함되도록 처리한다.

API Interceptor:

- `ACCESS_TOKEN_EXPIRED` 응답을 감지한다.
- 재발급 API를 호출한다.
- 새 Access Token을 저장한다.
- 실패했던 요청을 재시도한다.
- 재발급 실패 시 로그인 페이지로 이동한다.
- 여러 요청이 동시에 401을 받는 경우 재발급 요청이 중복되지 않도록 큐잉 처리한다.

Route Middleware:

- 인증이 필요한 라우트 접근 시 Access Token 또는 인증 상태를 확인한다.
- 인증되지 않은 사용자는 `/login`으로 리다이렉트한다.
- 로그인 사용자가 `/login`, `/signup`에 접근하면 `/reports`로 이동시킨다.

### 3.8 프론트엔드 개발 순서

1. Next.js 기본 구조 정리
2. 공통 레이아웃 구성
3. 공통 UI 컴포넌트 구현
4. 인증 API Client 및 Token Store 구현
5. Axios/Fetch Interceptor 구성
6. Route Middleware 구성
7. 로그인/회원가입 화면 구현
8. 리포트 목록 화면 구현
9. 리포트 상세 화면 구현
10. 마이페이지 조회이력 화면 구현
11. 로딩/에러/빈 상태 보강
12. 반응형 레이아웃 검증
13. TypeScript 타입 안정성 점검

## 4. 백엔드 설계 및 개발 계획

### 4.1 기술 스택

- Java JDK 25
- Spring Boot 3.x
- Spring Security
- Spring Data JPA
- QueryDSL JPA
- H2 Database MySQL mode
- Flyway
- Swagger/OpenAPI
- Gradle Multi Module

### 4.2 백엔드 아키텍처 원칙

백엔드는 클린 아키텍처 기반 멀티모듈 구조로 구성한다.

- `domain`은 순수 도메인 모델만 가진다.
- `core`는 유스케이스와 포트 인터페이스를 가진다.
- `adapter-outbound`는 JPA, HTTP Client 등 외부 기술 구현을 가진다.
- `adapter-inbound`는 메시징, 스케줄러 등 외부 진입점을 가진다.
- `display-api-app`은 외부망 BFF API다.
- `internal-api-app`은 내부망 비즈니스 API다.
- `worker-app`은 비동기 작업 실행 애플리케이션이다.

### 4.3 백엔드 모듈 구조 계획

```text
frontend/backend
├─ domain
├─ core
├─ display-api-app
├─ internal-api-app
├─ worker-app
├─ adapter-outbound
│  ├─ database-jpa
│  └─ client-http
├─ adapter-inbound
│  ├─ scheduler
│  └─ messaging-kafka
└─ support
   ├─ common
   └─ test-fixture
```

초기 구현에서는 `display-api-app`, `internal-api-app`, `domain`, `core`, `database-jpa`, `client-http`를 우선 구현한다. `worker-app`, `scheduler`, `messaging-kafka`는 골격을 먼저 만들고 실제 기능은 후순위로 둔다.

### 4.4 App 역할 분리

`display-api-app`:

- 외부망 API
- Next.js에서 호출하는 유일한 백엔드 API
- 로그인, 회원가입, 토큰 재발급, 로그아웃 제공
- 프론트 화면에 맞는 응답 DTO 구성
- 내부 비즈니스 데이터가 필요한 경우 `client-http`를 통해 `internal-api-app` 호출
- Swagger 제공

`internal-api-app`:

- 내부망 API
- 리포트 목록 조회
- 리포트 상세 조회
- 조회 이력 기록
- 마이페이지 조회 이력 조회
- `core` UseCase 호출
- Swagger 제공

`worker-app`:

- 비동기 작업 실행 애플리케이션
- 초기 단계에서는 실행 가능한 골격만 구성
- 추후 스케줄러, 이벤트 컨슈머, 배치 작업 확장

### 4.5 도메인 모델 계획

도메인 모델 후보:

- `Member`
- `Email`
- `Password`
- `PasswordPolicy`
- `MemberRole`
- `AuthToken`
- `RefreshToken`
- `CreditReport`
- `CreditReportId`
- `CreditReportTitle`
- `CreditGrade`
- `CreditScore`
- `Issuer`
- `IssuedDate`
- `TotalDebtAmount`
- `CreditCardLimitUsageRate`
- `RecentDelinquencyCount`
- `PersonalIdentifier`
- `MaskedPersonalIdentifier`
- `ReportViewHistory`
- `ReportViewHistoryId`

도메인 규칙 후보:

- 이메일은 유효한 형식이어야 한다.
- 비밀번호는 8자 이상이며 영문, 숫자, 특수문자를 포함해야 한다.
- 신용등급은 1등급부터 10등급까지만 허용한다.
- 신용점수는 정의된 최소/최대 범위 안에 있어야 한다.
- 총 대출 잔액은 0원 이상이어야 한다.
- 카드 한도 사용률은 0%부터 100% 사이여야 한다.
- 최근 1년 연체 건수는 0건 이상이어야 한다.
- 주민등록번호 등 민감정보는 외부 응답에서 반드시 마스킹되어야 한다.
- 사용자는 본인의 조회 이력만 조회할 수 있다.
- 상세 조회 시 조회 이력은 중복 제거 없이 항상 새로 기록한다.

### 4.6 Core UseCase 계획

인증 UseCase:

- `SignUpUseCase`
- `LoginUseCase`
- `ReissueTokenUseCase`
- `LogoutUseCase`

리포트 UseCase:

- `SearchCreditReportsUseCase`
- `GetCreditReportDetailUseCase`

조회이력 UseCase:

- `RecordReportViewHistoryUseCase`
- `SearchMyReportViewHistoriesUseCase`

상세 조회 UseCase는 리포트 상세 조회와 조회 이력 기록을 하나의 흐름으로 오케스트레이션한다.

```text
1. 사용자 권한 확인
2. 리포트 조회
3. 민감정보 마스킹용 응답 모델 생성
4. 조회 이력 저장
5. 상세 응답 반환
```

### 4.7 Port 설계 계획

Repository Port:

- `MemberRepositoryPort`
- `RefreshTokenRepositoryPort`
- `CreditReportRepositoryPort`
- `ReportViewHistoryRepositoryPort`

Security/Token Port:

- `PasswordEncoderPort`
- `TokenIssuerPort`
- `TokenParserPort`
- `RefreshTokenHasherPort`

External Client Port:

- `InternalReportClientPort`
- `InternalHistoryClientPort`

Port 구현체는 `adapter-outbound`에 둔다.

### 4.8 데이터베이스 설계 계획

주요 테이블:

- `members`
- `refresh_tokens`
- `credit_reports`
- `report_view_histories`

`members`:

- `id`
- `email`
- `password_hash`
- `role`
- `created_at`
- `updated_at`

`refresh_tokens`:

- `id`
- `member_id`
- `token_hash`
- `expires_at`
- `revoked`
- `created_at`
- `last_used_at`

`credit_reports`:

- `id`
- `title`
- `credit_grade`
- `credit_score`
- `total_debt_amount`
- `credit_card_limit_usage_rate`
- `recent_delinquency_count`
- `issuer_name`
- `issued_at`
- `personal_identifier`
- `created_at`
- `updated_at`

`report_view_histories`:

- `id`
- `member_id`
- `report_id`
- `viewed_at`

Flyway 구성:

```text
V1__create_members.sql
V2__create_refresh_tokens.sql
V3__create_credit_reports.sql
V4__create_report_view_histories.sql
V5__seed_members.sql
V6__seed_credit_reports.sql
```

더미 데이터는 검색, 필터, 정렬, 페이징 검증이 가능하도록 최소 50건 이상 생성한다. 신용등급은 1등급부터 10등급까지 고르게 분포시키고, 발급기관과 발급일도 다양하게 구성한다.

### 4.9 인증/보안 백엔드 전략

Access Token:

- JWT
- 짧은 만료 시간
- API 인증용
- 사용자 ID, 역할, 만료 시간 포함
- 민감정보는 포함하지 않음

Refresh Token:

- 랜덤 문자열 또는 JWT 중 랜덤 문자열 우선 검토
- 원문은 응답 Cookie로만 내려주고 DB에는 hash 저장
- H2/JPA로 저장
- 재발급 시 Rotation 적용
- 로그아웃 시 폐기
- 만료 또는 폐기된 Refresh Token 사용 시 재로그인 요구

Cookie 전략:

- `HttpOnly`
- `Secure`
- `SameSite=Lax` 또는 로컬 개발 환경 고려 후 결정
- Path는 재발급/로그아웃 API 범위로 제한 검토

Spring Security:

- `display-api-app`, `internal-api-app` 각각 Security Filter Chain 구성
- display API는 외부 인증/인가 담당
- internal API는 내부 호출 전용 인증 전략 적용
- 내부 API는 Next.js 클라이언트에서 직접 호출하지 못하도록 CORS 제한

권한 검증:

- 인증되지 않은 요청은 401
- 인증되었지만 권한이 없는 요청은 403
- 본인의 조회 이력만 조회 가능
- 상세 조회 이력 기록 시 인증 사용자 ID를 기준으로 저장

민감정보 보호:

- 비밀번호는 BCrypt로 해싱
- 주민등록번호 등 민감정보는 응답 DTO 생성 전에 도메인 또는 응용 계층에서 마스킹
- JWT payload에는 민감정보를 넣지 않음
- Refresh Token은 DB에 원문 저장 금지

### 4.10 API 설계 초안

Display API:

```text
POST /api/auth/signup
POST /api/auth/login
POST /api/auth/reissue
POST /api/auth/logout

GET /api/reports
GET /api/reports/{reportId}
GET /api/me/report-view-histories
```

Internal API:

```text
GET /internal/reports
GET /internal/reports/{reportId}
POST /internal/report-view-histories
GET /internal/members/{memberId}/report-view-histories
```

리포트 목록 조회 파라미터:

```text
keyword
grade
issuedFrom
issuedTo
sort
page
size
```

정렬 후보:

```text
ISSUED_AT_ASC
ISSUED_AT_DESC
CREDIT_SCORE_ASC
CREDIT_SCORE_DESC
```

### 4.11 Swagger 문서화 계획

`display-api-app` Swagger:

- 외부 프론트에서 호출 가능한 API 중심
- 인증 요청/응답
- 리포트 목록/상세 응답
- 조회이력 응답
- 에러 코드

`internal-api-app` Swagger:

- 내부 비즈니스 API 중심
- 내부 호출 헤더 규칙
- 리포트/조회이력 UseCase API
- 내부 에러 코드

Swagger 주소 예시:

```text
display-api-app: http://localhost:8080/swagger-ui/index.html
internal-api-app: http://localhost:8081/swagger-ui/index.html
```

### 4.12 백엔드 개발 순서

1. Gradle 멀티모듈 구조 생성
2. `domain` 모델 및 Value Object 구현
3. `core` UseCase와 Port 인터페이스 구현
4. Flyway migration 작성
5. JPA Entity, Repository Adapter 구현
6. QueryDSL 기반 리포트 검색 구현
7. JWT 발급/검증 구현
8. Refresh Token JPA 저장 및 Rotation 구현
9. Spring Security 구성
10. `internal-api-app` 리포트/조회이력 API 구현
11. `display-api-app` 인증 API 구현
12. `display-api-app`에서 internal API 호출 구현
13. Swagger 문서 구성
14. 더미 데이터 검증
15. 통합 테스트 또는 API 수동 검증

## 5. 화면 구성안

### 5.1 전체 레이아웃

기본 레이아웃은 Header, LNB, Content의 3단 구조로 구성한다.

Desktop/Tablet:

```text
┌──────────────────────────────────────────────┐
│ Header                        MyPage Logout  │
├──────────────┬───────────────────────────────┤
│ LNB          │ Content                       │
│ - Reports    │                               │
│ - Histories  │                               │
└──────────────┴───────────────────────────────┘
```

Mobile:

```text
┌──────────────────────────────────────────────┐
│ ☰ Header                      MyPage Logout  │
├──────────────────────────────────────────────┤
│ Content                                      │
└──────────────────────────────────────────────┘
```

모바일에서는 좌측 상단 햄버거 버튼으로 LNB를 열고 닫는다.

### 5.2 로그인 화면

경로:

```text
/login
```

구성:

- 이메일 입력
- 비밀번호 입력
- 로그인 버튼
- 회원가입 이동 링크
- 로그인 실패 에러 메시지
- 로딩 상태

동작:

- 로그인 성공 시 `/reports?page=1`로 이동
- 인증된 사용자가 접근하면 `/reports`로 이동
- 로그인 실패 시 에러 메시지 표시

### 5.3 회원가입 화면

경로:

```text
/signup
```

구성:

- 이메일 입력
- 비밀번호 입력
- 비밀번호 확인 입력
- 회원가입 버튼
- 로그인 이동 링크
- 이메일 형식 오류 표시
- 비밀번호 정책 오류 표시

동작:

- 회원가입 성공 시 로그인 페이지 또는 리포트 목록으로 이동
- 이메일 형식 검증
- 비밀번호 8자 이상, 영문/숫자/특수문자 조합 검증

### 5.4 리포트 목록 화면

경로:

```text
/reports
```

로그인 후 기본 페이지다.

상단 필터:

- 검색어 입력
- 신용등급 Select
- 발급일 기간 DateRangePicker
- 검색 버튼
- 초기화 버튼

상단 우측:

- 정렬 Select

테이블 컬럼:

| 컬럼 | 설명 |
| --- | --- |
| 리포트 아이디 | 리포트 고유 ID |
| 리포트 제목 | 상세 페이지 링크 |
| 신용등급 | 1등급부터 10등급 |
| 신용점수 | 숫자 |
| 발급기관명 | 발급기관 |
| 발급일 | 발급일자 |

하단:

- 페이지 버튼
- 페이지당 10건 고정

상태:

- 로딩 상태
- 에러 상태
- 검색 결과 없음 상태

URL Query Parameter 예시:

```text
/reports?keyword=서울&grade=1&issuedFrom=2026-01-01&issuedTo=2026-06-12&sort=ISSUED_AT_DESC&page=1
```

### 5.5 리포트 상세 화면

경로:

```text
/reports/[reportId]
```

구성:

- 리포트 제목
- 리포트 아이디
- 신용점수 숫자
- 신용점수 그래프
- 신용등급
- 발급기관
- 발급일자
- 총 대출 잔액
- 카드 한도 사용률
- 최근 1년 연체 건수
- 마스킹된 민감정보
- 목록으로 돌아가기 버튼

동작:

- 상세 조회 시 백엔드에서 조회 이력을 기록한다.
- 상세 조회 성공 후 조회이력 쿼리를 invalidation한다.
- 민감정보는 백엔드 응답에서 이미 마스킹된 값만 사용한다.

### 5.6 마이페이지 조회이력 화면

경로:

```text
/mypage/histories
```

구성:

- 조회 이력 목록 테이블
- 페이지네이션
- 최신순 정렬

테이블 컬럼 후보:

| 컬럼 | 설명 |
| --- | --- |
| 조회일시 | 사용자가 상세 페이지를 조회한 시각 |
| 리포트 아이디 | 리포트 고유 ID |
| 리포트 제목 | 상세 페이지 링크 |
| 신용등급 | 조회한 리포트의 신용등급 |
| 신용점수 | 조회한 리포트의 신용점수 |
| 발급기관명 | 발급기관 |
| 발급일 | 리포트 발급일 |

동작:

- 조회이력은 리포트 ID 기준 중복 제거를 하지 않는다.
- 같은 리포트를 여러 번 조회하면 여러 건으로 표시한다.
- 최신 조회순으로 정렬한다.
- 페이지당 10건으로 표시한다.

### 5.7 Header

구성:

- 서비스명
- 현재 사용자 이메일 또는 마이페이지 버튼
- 로그아웃 버튼
- 모바일 햄버거 버튼

동작:

- 마이페이지 버튼 클릭 시 `/mypage/histories` 이동
- 로그아웃 클릭 시 Refresh Token 폐기 후 `/login` 이동

### 5.8 LNB

메뉴:

- 리포트 목록
- 조회 이력

동작:

- 현재 경로에 따라 active 상태 표시
- 모바일에서는 오버레이 또는 슬라이드 패널로 표시

## 6. 구현 완료 기준

### 6.1 기능 완료 기준

- 회원가입이 정상 동작한다.
- 로그인이 정상 동작한다.
- Access Token 만료 시 자동 재발급이 동작한다.
- Refresh Token 만료 또는 폐기 시 로그인 페이지로 이동한다.
- 리포트 목록 검색, 필터, 정렬, 페이징이 동작한다.
- 새로고침 후에도 검색 조건과 페이지가 유지된다.
- 리포트 상세 화면이 동작한다.
- 상세 조회 시 조회 이력이 기록된다.
- 조회이력 페이지가 최신순, 중복 제거 없음, 페이징으로 동작한다.
- 인증되지 않은 사용자는 보호 페이지에 접근할 수 없다.

## 7. 권장 작업 순서

1. 백엔드 멀티모듈 골격 생성
2. 도메인 모델과 DB 스키마 설계
3. Flyway migration 및 seed 데이터 작성
4. internal API 리포트/조회이력 기능 구현
5. display API 인증 기능 구현
6. display API에서 internal API 호출 구현
7. Swagger 문서 정리
8. Next.js 레이아웃 및 공통 UI 구현
9. 프론트 인증 흐름 구현
10. 프론트 리포트 목록/상세/조회이력 구현
11. TanStack Query 캐싱 및 invalidation 보강
12. 반응형 UI 검증
13. README 작성
14. 전체 시나리오 통합 검증

## 8. 주요 검증 시나리오

1. 회원가입 후 로그인한다.
2. 로그인 후 `/reports?page=1`로 이동한다.
3. 검색어, 신용등급, 발급일 기간, 정렬 조건을 변경한다.
4. 새로고침 후 조건이 유지되는지 확인한다.
5. 리포트 상세 페이지로 이동한다.
6. 신용점수 그래프, 신용등급, 발급기관, 발급일, 총 대출 잔액, 카드 한도 사용률, 최근 1년 연체 건수, 마스킹된 민감정보를 확인한다.
7. 마이페이지 조회이력으로 이동한다.
8. 방금 조회한 리포트가 최신순으로 기록되었는지 확인한다.
9. 같은 리포트를 다시 조회한 뒤 조회이력이 중복 제거 없이 추가되는지 확인한다.
10. Access Token 만료 상황에서 자동 재발급 후 기존 요청이 재시도되는지 확인한다.
11. Refresh Token 만료 또는 폐기 상황에서 로그인 페이지로 이동하는지 확인한다.
12. 인증 없이 보호 페이지에 접근하면 로그인 페이지로 이동하는지 확인한다.
