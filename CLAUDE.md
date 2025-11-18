# CLAUDE.md - AI 알고리즘 학습 로드맵 서비스

> **AI Assistant를 위한 종합 개발 가이드**
>
> 이 문서는 AI 어시스턴트가 이 코드베이스에서 효과적으로 작업할 수 있도록 프로젝트 구조, 컨벤션, 워크플로우를 설명합니다.

---

## 📋 목차

1. [중요 작업 원칙 (CRITICAL)](#중요-작업-원칙-critical)
2. [프로젝트 개요](#프로젝트-개요)
3. [기술 스택](#기술-스택)
4. [아키텍처 구조](#아키텍처-구조)
5. [모듈 구조](#모듈-구조)
6. [데이터베이스 스키마](#데이터베이스-스키마)
7. [API 엔드포인트](#api-엔드포인트)
8. [Kotlin 코딩 컨벤션](#kotlin-코딩-컨벤션)
9. [개발 워크플로우](#개발-워크플로우)
10. [테스트 전략](#테스트-전략)
11. [보안 가이드라인](#보안-가이드라인)
12. [Git & 커밋 규칙](#git--커밋-규칙)
13. [환경 설정](#환경-설정)
14. [자주 사용하는 명령어](#자주-사용하는-명령어)

---

## 🚨 중요 작업 원칙 (CRITICAL)

### 필수 준수 사항

**⚠️ 이 원칙들은 반드시 지켜야 합니다:**

1. **의사결정 시 사용자 확인 필수**
   - 결정하기 애매한 사항이 있으면 **무조건 사용자에게 요청**할 것
   - 추측이나 가정으로 진행하지 말 것

2. **커밋 단위로 보고**
   - 작업을 커밋 단위로 나누어 사용자에게 보고할 것
   - 작업 진행상황을 관련 문서에 **항상 최신화**할 것

3. **커밋은 직접하지 말 것**
   - 커밋 메시지만 **한국어 설명 기반**으로 추천할 것
   - 실제 커밋은 사용자가 직접 수행

4. **구현 전 코드 읽기 필수**
   - 항상 구현할 때는 **관련 코드를 먼저 읽고** 오류가 나지 않도록 구현
   - 맥락 없이 코드를 작성하지 말 것

5. **빌드/테스트는 사용자에게 요청**
   - 빌드나 테스트 실행은 **직접 돌리지 않고** 사용자에게 결과를 요청
   - 사용자가 직접 확인할 수 있도록 안내만 제공

6. **에러 해결 시 충분한 조사**
   - 에러 해결 시 필요한 정보의 코드를 먼저 검색
   - 충분히 숙지한 후 원인 파악 → 최적의 해법 제시

7. **Kotlin 스프링 특성 고려**
   - 자바 스프링이 **아니라** 코틀린 스프링임을 유념
   - Kotlin 특징의 유의사항(Null Safety, Data Class, Coroutines 등) 숙지

---

## 📖 프로젝트 개요

### 서비스명
**AI 알고리즘 학습 로드맵 서비스 (Algoroadmap Service)**

### 목표
- solved.ac API를 활용한 **개인화된 알고리즘 학습 로드맵** 제공
- 사용자의 약점 분석 및 기업별 맞춤형 커리큘럼 생성
- AI 기반 코드 리뷰 시스템 (향후)

### 개발 시작일
2025-08-27

### 현재 상태
- ✅ **Phase 1 (MVP)**: 완료 - 인증, 동기화, 대시보드
- ✅ **Phase 2 (로드맵)**: 완료 - 로드맵 생성 알고리즘 및 CRUD API
- ⏳ **Phase 3 (AI 리뷰)**: 대기 중
- ⏳ **Phase 4 (프론트엔드)**: 대기 중

---

## 🛠️ 기술 스택

### Backend
| 항목 | 기술 | 버전 |
|------|------|------|
| **언어** | Kotlin | 2.1.0 |
| **프레임워크** | Spring Boot | 3.4.1 |
| **Java** | OpenJDK | 21 |
| **빌드 도구** | Gradle | 8.5 |
| **데이터베이스** | PostgreSQL | 15 |
| **ORM** | Spring Data JPA + Hibernate | - |
| **쿼리 빌더** | QueryDSL | 5.0.0 |
| **인증** | Spring Security + OAuth2 Client | - |
| **JWT** | jjwt | 0.11.5 |
| **API 문서** | SpringDoc OpenAPI 3.0 (Swagger UI) | 2.8.0 |
| **HTTP 클라이언트** | Spring WebFlux (WebClient) | - |
| **비동기** | Kotlin Coroutines | - |
| **캐시** | Redis | 7 |

### Frontend
| 항목 | 기술 | 버전 |
|------|------|------|
| **프레임워크** | Next.js (with Turbopack) | 15.5.2 |
| **런타임** | React | 19.1.0 |
| **언어** | TypeScript | 5 |
| **스타일링** | Tailwind CSS | 4 |
| **상태 관리** | Zustand | 5.0.8 |
| **데이터 페칭** | TanStack Query (React Query) | 5.85.5 |
| **HTTP 클라이언트** | Axios | 1.11.0 |
| **UI 컴포넌트** | Headless UI, Lucide React | 2.2.7 |
| **차트** | Recharts | 3.1.2 |

### Infrastructure
| 항목 | 기술 |
|------|------|
| **컨테이너** | Docker + Docker Compose |
| **개발 도구** | Spring Boot DevTools |
| **향후 배포** | AWS EC2/RDS 또는 Naver Cloud |

---

## 🏗️ 아키텍처 구조

### Clean Architecture + Hexagonal Architecture

이 프로젝트는 **Clean Architecture**를 엄격히 준수합니다.

#### 의존성 방향
```
Presentation → Application → Domain ← Infrastructure
```

#### 계층별 책임

| 계층 | 책임 | 외부 의존성 |
|------|------|-------------|
| **Domain** | 순수 비즈니스 로직 | JPA 어노테이션만 허용 |
| **Application** | 유스케이스 조정 | Domain에만 의존 |
| **Infrastructure** | 기술적 구현 (DB, API) | Domain 인터페이스 구현 |
| **Presentation** | REST API, HTTP 계층 | 모든 계층에 의존 가능 |

#### 디렉토리 구조

```
/home/user/AiReport/
├── domain/                     # 도메인 계층 (순수 Kotlin)
│   ├── entity/                # 도메인 엔티티
│   │   ├── User.kt
│   │   ├── Problem.kt
│   │   ├── Company.kt
│   │   ├── Roadmap.kt
│   │   ├── RoadmapWeek.kt
│   │   ├── RoadmapProblem.kt
│   │   └── ...
│   ├── vo/                    # Value Objects (타입 안전성)
│   │   ├── Email.kt
│   │   ├── ProblemDifficulty.kt
│   │   ├── SolvedAcHandle.kt
│   │   └── ...
│   ├── repository/            # 리포지토리 인터페이스
│   ├── service/               # 도메인 서비스 인터페이스
│   └── exception/             # 도메인 예외
│
├── application/               # 애플리케이션 계층
│   ├── dto/                   # 요청/응답 DTO
│   └── service/               # 애플리케이션 서비스 (유스케이스)
│       ├── AuthService.kt
│       ├── CompanyApplicationService.kt
│       ├── DashboardApplicationService.kt
│       └── RoadmapApplicationService.kt
│
├── infrastructure/            # 인프라 계층
│   ├── persistence/           # JPA 리포지토리 구현
│   ├── external/              # 외부 API 클라이언트
│   │   ├── GoogleOAuthClient.kt
│   │   └── SolvedAcApiClient.kt
│   ├── config/                # 설정 파일
│   │   ├── SecurityConfig.kt
│   │   ├── JwtTokenProvider.kt
│   │   ├── OpenApiConfig.kt
│   │   └── ...
│   ├── security/              # 보안 필터
│   │   └── JwtAuthenticationFilter.kt
│   └── service/               # 도메인 서비스 구현체
│       ├── DashboardServiceImpl.kt
│       ├── RoadmapGenerationServiceImpl.kt
│       └── ...
│
├── presentation/              # 프레젠테이션 계층
│   ├── controller/            # REST 컨트롤러
│   │   ├── AuthController.kt
│   │   ├── DashboardController.kt
│   │   ├── CompanyController.kt
│   │   ├── RoadmapController.kt
│   │   └── ...
│   ├── exception/             # 글로벌 예외 처리
│   │   ├── GlobalExceptionHandler.kt
│   │   └── ErrorCode.kt
│   ├── security/              # 보안 유틸리티
│   └── src/main/resources/
│       └── application.yml    # 설정 파일
│
├── frontend/                  # 프론트엔드 (Next.js)
│   ├── src/
│   │   ├── app/              # Next.js 페이지
│   │   ├── components/       # React 컴포넌트
│   │   ├── stores/           # Zustand 상태 관리
│   │   └── types/            # TypeScript 타입
│   └── ...
│
├── docker/                    # Docker 스크립트
├── markdown/                  # 프로젝트 문서
│   ├── 기획안.md
│   ├── 개발가이드라인.md
│   ├── API명세.md
│   └── ...
├── build.gradle.kts           # 루트 빌드 설정
├── settings.gradle.kts        # 멀티모듈 설정
└── 개발진행계획.md
```

---

## 📦 모듈 구조

### 1. Domain 모듈 (`domain/`)

**역할**: 핵심 비즈니스 로직 및 도메인 모델

**주요 컴포넌트**:

#### Entities
- `User`: 사용자 정보 (Google ID, solved.ac 데이터, 구독 플랜)
- `Problem`: 백준 문제 (문제 번호, 제목, 난이도, 태그)
- `Company`: 기업 정보 (이름, 로고, 설명)
- `CompanyProfileTag`: 기업별 알고리즘 태그 가중치
- `Roadmap`: 사용자의 학습 로드맵
- `RoadmapWeek`: 로드맵의 주차별 커리큘럼
- `RoadmapProblem`: 각 주차의 문제 목록
- `UserSolvedProblem`: 사용자가 푼 문제 기록
- `CodeReview`: AI 코드 리뷰 기록

#### Value Objects (타입 안전성)
```kotlin
@JvmInline
value class Email(val value: String) {
    init {
        require(value.matches(emailRegex)) { "Invalid email format" }
    }
}

@JvmInline
value class ProblemDifficulty(val value: Int) {
    init {
        require(value in 1..30) { "Difficulty must be 1-30" }
    }
}
```

#### Repository Interfaces
도메인이 정의한 계약 (Infrastructure가 구현)

#### Domain Service Interfaces
- `RoadmapGenerationService`: 로드맵 생성 알고리즘
- `DashboardService`: 대시보드 데이터 생성
- `SolvedAcService`: solved.ac 데이터 동기화
- `OAuthService`: OAuth 인증
- `TokenService`: JWT 토큰 관리

#### Domain Exceptions
```kotlin
sealed class DomainException(message: String, cause: Throwable? = null) :
    RuntimeException(message, cause) {
    class UserNotFoundException(userId: Long) : DomainException(...)
    class RoadmapNotFoundException(...) : DomainException(...)
    class SyncInProgressException(...) : DomainException(...)
}
```

### 2. Application 모듈 (`application/`)

**역할**: 유스케이스 조정 및 비즈니스 워크플로우

**주요 컴포넌트**:

#### DTOs
- 요청 DTO: `CreateRoadmapRequest`, `UpdateHandleRequest`, ...
- 응답 DTO: `DashboardResponse`, `RoadmapResponse`, `CompanyResponse`, ...

#### Application Services
- `AuthService`: 인증 관련 유스케이스
- `CompanyApplicationService`: 기업 목록 조회
- `DashboardApplicationService`: 대시보드 데이터 조합
- `RoadmapApplicationService`: 로드맵 생성/조회/삭제
- `UserSyncApplicationService`: solved.ac 동기화 조정

### 3. Infrastructure 모듈 (`infrastructure/`)

**역할**: 기술적 구현 세부사항

**주요 컴포넌트**:

#### Persistence (JPA)
- Spring Data JPA 리포지토리 구현
- QueryDSL 쿼리
- `@Entity` 매핑

#### External API Clients
```kotlin
@Component
class SolvedAcApiClient(
    @Qualifier("solvedAcWebClient") private val webClient: WebClient
) {
    suspend fun getUser(handle: String): SolvedAcUserResponse
    suspend fun getUserProblems(handle: String, page: Int): SolvedAcProblemsResponse
}

@Component
class GoogleOAuthClient(
    @Qualifier("googleOAuthWebClient") private val webClient: WebClient,
    private val oauthProperties: OAuthProperties
) {
    suspend fun getUserInfo(accessToken: String): GoogleUserInfo
}
```

#### Configuration
- `SecurityConfig`: Spring Security 설정
- `JwtTokenProvider`: JWT 토큰 생성/검증
- `OpenApiConfig`: Swagger 설정
- `WebClientConfig`: WebClient 빈 설정

#### Service Implementations
도메인 서비스 인터페이스의 구현체

#### Test Data Initializer
```kotlin
@Component
@ConditionalOnProperty(
    name = ["app.dev.init-test-data"],
    havingValue = "true"
)
class TestDataInitializer : ApplicationRunner {
    // 개발 환경 테스트 데이터 자동 생성
}
```

### 4. Presentation 모듈 (`presentation/`)

**역할**: REST API 엔드포인트 및 HTTP 계층

**주요 컴포넌트**:

#### Controllers
- `AuthController`: Google OAuth 로그인/로그아웃
- `UserController`: 사용자 정보 조회/수정
- `DashboardController`: 대시보드 조회
- `CompanyController`: 기업 목록 조회
- `RoadmapController`: 로드맵 CRUD
- `HealthController`: 헬스 체크

#### Global Exception Handler
```kotlin
@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(DomainException.UserNotFoundException::class)
    fun handleUserNotFound(ex: DomainException.UserNotFoundException): ResponseEntity<ErrorResponse>

    @ExceptionHandler(DomainException.RoadmapNotFoundException::class)
    fun handleRoadmapNotFound(ex: DomainException.RoadmapNotFoundException): ResponseEntity<ErrorResponse>
}
```

#### Error Code Enum
```kotlin
enum class ErrorCode(val message: String) {
    USER_NOT_FOUND("사용자를 찾을 수 없습니다"),
    ROADMAP_NOT_FOUND("로드맵을 찾을 수 없습니다"),
    SYNC_IN_PROGRESS("동기화가 이미 진행 중입니다"),
    INVALID_TOKEN("유효하지 않은 토큰입니다"),
    // ...
}
```

---

## 🗄️ 데이터베이스 스키마

### ERD (Entity Relationship Diagram)

```
User (users)
├── 1:N → UserSolvedProblem (user_solved_problems)
├── 1:N → Roadmap (roadmaps)
└── 1:N → CodeReview (code_reviews)

Company (companies)
├── 1:N → CompanyProfileTag (company_profile_tags)
└── 1:N → Roadmap (roadmaps)

Problem (problems)
├── 1:N → UserSolvedProblem
├── 1:N → RoadmapProblem (roadmap_problems)
├── 1:N → CodeReview
└── @ElementCollection → problem_tags

Roadmap (roadmaps)
└── 1:N → RoadmapWeek (roadmap_weeks)

RoadmapWeek (roadmap_weeks)
└── 1:N → RoadmapProblem (roadmap_problems)
```

### 주요 테이블

#### users
```sql
- id: BIGSERIAL PRIMARY KEY
- google_id: VARCHAR(255) UNIQUE NOT NULL -- Google OAuth ID
- email: VARCHAR(255) NOT NULL
- profile_image_url: VARCHAR(500)
- solved_ac_handle: VARCHAR(100)          -- solved.ac 핸들
- solved_ac_class: INT                    -- 티어 (1-30)
- solved_count: INT DEFAULT 0             -- 푼 문제 수
- rank: INT                               -- 순위
- subscription_plan: VARCHAR(20)          -- FREE / PREMIUM
- daily_review_used: INT DEFAULT 0        -- 일일 리뷰 사용 횟수
- last_synced_at: TIMESTAMP               -- 마지막 동기화 시각
- created_at: TIMESTAMP
- updated_at: TIMESTAMP
```

#### problems
```sql
- id: BIGINT PRIMARY KEY                  -- 백준 문제 번호 (자동 증가 X)
- title: VARCHAR(200) NOT NULL
- difficulty: INT NOT NULL                -- 난이도 (1-30)
- tags: TEXT[]                            -- 알고리즘 태그 배열
- created_at: TIMESTAMP
```

#### companies
```sql
- id: BIGSERIAL PRIMARY KEY
- name: VARCHAR(100) UNIQUE NOT NULL
- logo_url: VARCHAR(500)
- description: TEXT
- created_at: TIMESTAMP
```

#### company_profile_tags
```sql
- id: BIGSERIAL PRIMARY KEY
- company_id: BIGINT REFERENCES companies(id)
- tag: VARCHAR(50) NOT NULL               -- 알고리즘 태그
- weight: DOUBLE PRECISION DEFAULT 1.0    -- 중요도 (0.0-1.0)
```

#### roadmaps
```sql
- id: BIGSERIAL PRIMARY KEY
- user_id: BIGINT REFERENCES users(id)
- company_id: BIGINT REFERENCES companies(id)
- duration_in_months: INT NOT NULL        -- 로드맵 기간 (개월)
- is_active: BOOLEAN DEFAULT true         -- 활성화 여부
- completed_at: TIMESTAMP                 -- 완료 시각
- created_at: TIMESTAMP
- updated_at: TIMESTAMP
```

#### roadmap_weeks
```sql
- id: BIGSERIAL PRIMARY KEY
- roadmap_id: BIGINT REFERENCES roadmaps(id)
- week_number: INT NOT NULL               -- 주차 번호
- title: VARCHAR(200)                     -- 주차 제목 (예: "약점 집중 - 동적 계획법")
- description: TEXT                       -- 주차 설명
```

#### roadmap_problems
```sql
- id: BIGSERIAL PRIMARY KEY
- roadmap_week_id: BIGINT REFERENCES roadmap_weeks(id)
- problem_id: BIGINT REFERENCES problems(id)
- order_in_week: INT NOT NULL             -- 주차 내 순서
- recommended_tag: VARCHAR(50)            -- 추천 태그
- difficulty_reason: TEXT                 -- 난이도 선정 이유
```

#### user_solved_problems
```sql
- id: BIGSERIAL PRIMARY KEY
- user_id: BIGINT REFERENCES users(id)
- problem_id: BIGINT REFERENCES problems(id)
- solved_at: TIMESTAMP                    -- 풀이 시각
- UNIQUE(user_id, problem_id)
```

#### code_reviews
```sql
- id: BIGSERIAL PRIMARY KEY
- user_id: BIGINT REFERENCES users(id)
- problem_id: BIGINT REFERENCES problems(id)
- submitted_code: TEXT                    -- 제출한 코드
- review_content: TEXT                    -- AI 리뷰 내용
- language: VARCHAR(20)                   -- 프로그래밍 언어
- created_at: TIMESTAMP
```

---

## 🌐 API 엔드포인트

모든 API는 `/api/v1` prefix를 사용합니다 (`application.yml`에 설정).

### 인증 (`/auth`)

| Method | Endpoint | 설명 | 인증 필요 |
|--------|----------|------|-----------|
| GET | `/auth/google` | Google OAuth 로그인 시작 | ❌ |
| GET | `/auth/google/callback` | OAuth 콜백 핸들러 | ❌ |
| POST | `/auth/logout` | 로그아웃 (JWT 쿠키 삭제) | ✅ |

### 사용자 (`/users`)

| Method | Endpoint | 설명 | 인증 필요 |
|--------|----------|------|-----------|
| GET | `/users/me` | 현재 사용자 정보 조회 | ✅ |
| PUT | `/users/me/handle` | solved.ac 핸들 등록/수정 | ✅ |

### 데이터 동기화 (`/users/me/sync`)

| Method | Endpoint | 설명 | 인증 필요 |
|--------|----------|------|-----------|
| POST | `/users/me/sync` | solved.ac 데이터 동기화 시작 | ✅ |
| GET | `/users/me/sync/status` | 동기화 상태 조회 | ✅ |

### 대시보드 (`/dashboard`)

| Method | Endpoint | 설명 | 인증 필요 |
|--------|----------|------|-----------|
| GET | `/dashboard/me` | 개인화 대시보드 데이터 | ✅ |

### 기업 (`/companies`)

| Method | Endpoint | 설명 | 인증 필요 |
|--------|----------|------|-----------|
| GET | `/companies` | 기업 목록 조회 (페이징) | ✅ |
| GET | `/companies/{id}` | 기업 상세 조회 | ✅ |

### 로드맵 (`/roadmaps`)

| Method | Endpoint | 설명 | 인증 필요 |
|--------|----------|------|-----------|
| POST | `/roadmaps` | 새 로드맵 생성 | ✅ |
| GET | `/roadmaps/me` | 활성 로드맵 조회 (주차 필터 가능) | ✅ |
| GET | `/roadmaps/{id}` | 특정 로드맵 조회 | ✅ |
| DELETE | `/roadmaps/{id}` | 로드맵 비활성화 | ✅ |

### 헬스 체크 (`/health`)

| Method | Endpoint | 설명 | 인증 필요 |
|--------|----------|------|-----------|
| GET | `/health` | API 헬스 상태 | ❌ |

### API 문서

| Endpoint | 설명 |
|----------|------|
| `/swagger-ui.html` | Swagger UI (API 테스트) |
| `/api-docs` | OpenAPI JSON 스펙 |

**인증 방식**: JWT 토큰을 **HttpOnly 쿠키**로 전달 (XSS 방지)

---

## 💻 Kotlin 코딩 컨벤션

### 네이밍 규칙

```kotlin
// 클래스명: PascalCase
class UserSyncService
class RoadmapGenerationServiceImpl

// 함수명: camelCase, 동사로 시작
fun syncUserData()
fun generateRoadmap()
fun validateRequest()

// 상수: UPPER_SNAKE_CASE
companion object {
    private const val MAX_RETRY_COUNT = 3
    private const val API_TIMEOUT_SECONDS = 30L
}

// Boolean: is/has/can 접두사
val isValidUser: Boolean
val hasPermission: Boolean
val canCreateRoadmap: Boolean

// 프라이빗 프로퍼티: camelCase
private val userRepository: UserRepository
```

### Kotlin 관용구 활용

#### 1. Data Class
```kotlin
// ✅ 좋은 예
data class CreateRoadmapRequest(
    val companyId: Long,
    val durationInMonths: Int
)

data class ApiResponse<T>(
    val data: T? = null,
    val error: ErrorResponse? = null,
    val pagination: Pagination? = null
)
```

#### 2. Sealed Class (상태 표현)
```kotlin
// ✅ 도메인 예외
sealed class DomainException(message: String, cause: Throwable? = null) :
    RuntimeException(message, cause) {
    class UserNotFoundException(userId: Long) : DomainException("사용자를 찾을 수 없습니다: $userId")
    class RoadmapNotFoundException(roadmapId: Long) : DomainException("로드맵을 찾을 수 없습니다: $roadmapId")
}

// ✅ 동기화 상태
sealed class SyncStatus {
    object Idle : SyncStatus()
    data class InProgress(val progress: Int, val message: String) : SyncStatus()
    data class Completed(val completedAt: LocalDateTime) : SyncStatus()
    data class Failed(val error: String) : SyncStatus()
}
```

#### 3. Value Class (타입 안전성, 제로 오버헤드)
```kotlin
@JvmInline
value class Email(val value: String) {
    init {
        require(value.matches(Regex("^[A-Za-z0-9+_.-]+@(.+)$"))) {
            "Invalid email format: $value"
        }
    }
}

@JvmInline
value class ProblemDifficulty(val value: Int) {
    init {
        require(value in 1..30) { "Difficulty must be between 1 and 30" }
    }
}
```

#### 4. Extension Function
```kotlin
// ✅ 엔티티 → DTO 변환
fun User.toResponse(): UserResponse = UserResponse(
    id = this.id,
    email = this.email.value,
    handle = this.solvedAcHandle?.value,
    solvedCount = this.solvedCount
)

fun Roadmap.toResponse(): RoadmapResponse = RoadmapResponse(
    id = this.id,
    companyName = this.company.name.value,
    durationInMonths = this.durationInMonths,
    weeks = this.weeks.map { it.toResponse() }
)
```

#### 5. Null Safety
```kotlin
// ✅ Safe Call + Elvis Operator
val handle: String = user.solvedAcHandle?.value ?: "Unknown"

// ✅ Let + Safe Call
user.solvedAcHandle?.let { handle ->
    solvedAcClient.getUserData(handle)
}

// ✅ 조기 반환 (Early Return)
fun processUser(userId: Long): UserResponse {
    val user = userRepository.findById(userId)
        ?: throw DomainException.UserNotFoundException(userId)

    return user.toResponse()
}
```

#### 6. 코루틴 (Coroutines)
```kotlin
// ✅ Suspend 함수
suspend fun syncUserData(handle: SolvedAcHandle): Result<Unit> {
    val user = solvedAcClient.getUser(handle)
    val problems = solvedAcClient.getUserProblems(handle)
    // ...
}

// ✅ 컨트롤러에서 runBlocking 래핑
@PostMapping("/sync")
fun syncData(@RequestBody request: SyncRequest): ResponseEntity<SyncResponse> = runBlocking {
    val result = syncService.syncUserData(request.handle)
    // ...
}
```

### 함수 작성 원칙

#### 단일 책임 원칙
```kotlin
// ✅ 좋은 예: 하나의 일만 수행
fun validateRoadmapRequest(request: CreateRoadmapRequest): ValidationResult {
    return when {
        request.companyId <= 0 -> ValidationResult.failure("잘못된 회사 ID")
        request.durationInMonths !in 1..12 -> ValidationResult.failure("기간은 1-12개월만 가능")
        else -> ValidationResult.success()
    }
}
```

#### 조기 반환 (Early Return)
```kotlin
// ✅ 좋은 예
fun generateRoadmap(userId: Long, companyId: Long): Roadmap {
    val user = userRepository.findById(userId)
        ?: throw DomainException.UserNotFoundException(userId)

    if (roadmapRepository.hasActiveRoadmap(userId)) {
        throw DomainException.ActiveRoadmapExistsException(userId)
    }

    val company = companyRepository.findById(companyId)
        ?: throw DomainException.CompanyNotFoundException(companyId)

    return roadmapGenerator.generate(user, company)
}
```

### 의존성 주입 원칙

```kotlin
// ❌ 나쁜 예 - 구체 클래스 의존
class UserService(
    private val userJpaRepository: UserJpaRepository
)

// ✅ 좋은 예 - 인터페이스 의존 (Domain 인터페이스)
class UserService(
    private val userRepository: UserRepository  // Domain 인터페이스
)
```

---

## 🔄 개발 워크플로우

### 1. 새 기능 개발 프로세스

#### Step 1: 요구사항 확인
- 사용자 요청 내용 정확히 파악
- 애매한 사항은 **즉시 사용자에게 질문**

#### Step 2: 관련 코드 조사
```bash
# 관련 코드 검색
Grep: pattern="class UserService"
Grep: pattern="fun syncUserData"

# 파일 읽기
Read: domain/entity/User.kt
Read: infrastructure/persistence/UserRepository.kt
```

#### Step 3: 설계 및 계획
- Clean Architecture 계층별로 변경사항 파악:
  1. Domain (엔티티, VO, 인터페이스)
  2. Application (DTO, 서비스)
  3. Infrastructure (구현체, 설정)
  4. Presentation (컨트롤러)

#### Step 4: 구현
- **Domain → Application → Infrastructure → Presentation** 순서로 개발
- 각 파일 수정 후 **사용자에게 보고**

#### Step 5: 문서 업데이트
- API 명세 업데이트 (`markdown/API명세.md`)
- 개발 진행 계획 업데이트 (`개발진행계획.md`)

#### Step 6: 커밋 메시지 제안
```
# 커밋 메시지 형식 (한국어)
feat: 로드맵 생성 API 구현
fix: 사용자 동기화 시 중복 문제 해결
refactor: Value Object 패턴 도입으로 타입 안전성 개선
docs: API 명세 업데이트 - 로드맵 엔드포인트 추가
```

### 2. 버그 수정 프로세스

#### Step 1: 에러 정보 수집
- 에러 메시지, 스택 트레이스 확인
- 관련 코드 읽기

#### Step 2: 원인 파악
```kotlin
// 관련 코드 검색
Grep: pattern="class RoadmapService"
Grep: pattern="fun generateRoadmap"
Read: infrastructure/service/RoadmapGenerationServiceImpl.kt
```

#### Step 3: 해결 방안 제시
- **여러 해결 방안** 제시 (장단점 포함)
- 사용자에게 선택 요청

#### Step 4: 수정 및 검증
- 코드 수정
- 사용자에게 **테스트 실행 요청** (직접 실행 금지)

### 3. 테스트 가이드

```kotlin
// 사용자에게 테스트 실행 요청 메시지 예시
"""
다음 명령어로 빌드 및 테스트를 실행해주세요:

./gradlew build

테스트 결과를 공유해주시면 추가 조치를 진행하겠습니다.
"""
```

---

## 🧪 테스트 전략

### 현재 상태
- 테스트 인프라는 설정되어 있으나 **테스트 파일은 아직 없음**
- JUnit 5, Kotlin Test, Spring Boot Test Starter 설정 완료

### 테스트 데이터 전략

#### TestDataInitializer
개발 환경에서 자동으로 테스트 데이터 생성:

**위치**: `infrastructure/config/TestDataInitializer.kt`

**활성화 조건**:
```yaml
# application.yml
app:
  dev:
    init-test-data: true  # 이 값이 true일 때만 실행
```

**생성되는 데이터**:
1. **테스트 사용자 4명**:
   - `test_user_1`: Free 플랜, Class 5, 150문제
   - `test_user_2`: Premium 플랜, Class 3, 80문제
   - `premium_user`: Premium 플랜, Class 7, 300문제
   - `newbie_user`: Free 플랜, Class 1, 10문제

2. **테스트 문제**: 다양한 난이도와 태그

3. **사용자 풀이 기록**: 각 사용자별 풀이 이력

4. **기업 데이터**: 카카오, 네이버, 토스 등 10개 기업

### 추천 테스트 구조 (향후 구현)

```kotlin
// 1. 단위 테스트 - Domain/Application 계층
@Test
fun `로드맵 생성 시 사용자 약점 태그 우선 배치`() {
    // given: 사용자의 약점 태그 설정
    // when: 로드맵 생성
    // then: 약점 태그가 앞 주차에 배치되는지 검증
}

// 2. 통합 테스트 - Repository 계층
@DataJpaTest
class UserRepositoryTest {
    @Test
    fun `핸들로 사용자 조회 성공`() { }
}

// 3. E2E 테스트 - Controller 계층
@SpringBootTest
@AutoConfigureMockMvc
class RoadmapControllerTest {
    @Test
    fun `로드맵 생성 API 호출 성공`() { }
}
```

---

## 🔒 보안 가이드라인

### 1. JWT 토큰 처리

#### JWT 설정
```yaml
# application.yml
app:
  jwt:
    secret: ${JWT_SECRET:default-secret-for-local-development-only}
    expiration: ${JWT_EXPIRATION:3600000}  # 1시간 (밀리초)
```

#### JWT 토큰 생성/검증
**위치**: `infrastructure/config/JwtTokenProvider.kt`

**주의사항**:
- ❌ **절대 비밀키를 로그에 출력하지 마세요**
- ❌ **코드에 하드코딩하지 마세요**
- ✅ 환경 변수로 관리

#### 쿠키 기반 인증
```kotlin
// JWT를 HttpOnly 쿠키로 전달 (XSS 방지)
val cookie = ResponseCookie.from("accessToken", jwtToken)
    .httpOnly(true)
    .secure(false)  // 로컬 개발: false, 프로덕션: true
    .path("/")
    .maxAge(3600)
    .sameSite("Lax")
    .build()
```

### 2. 입력값 검증

```kotlin
// ✅ Bean Validation 활용
data class CreateRoadmapRequest(
    @field:Positive(message = "회사 ID는 양수여야 합니다")
    val companyId: Long,

    @field:Min(value = 1, message = "최소 1개월")
    @field:Max(value = 12, message = "최대 12개월")
    val durationInMonths: Int
)
```

### 3. SQL Injection 방지

```kotlin
// ✅ JPA 쿼리 사용 (파라미터 바인딩)
@Query("SELECT u FROM User u WHERE u.solvedAcHandle = :handle")
fun findByHandle(@Param("handle") handle: String): User?

// ❌ 절대 문자열 연결로 쿼리 작성 금지
// "SELECT * FROM users WHERE handle = '$handle'"  // 위험!
```

### 4. 민감 정보 관리

```yaml
# ✅ 환경 변수 사용
app:
  jwt:
    secret: ${JWT_SECRET:default-for-local-only}
  external-api:
    openai:
      api-key: ${OPENAI_API_KEY:}

spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: ${GOOGLE_CLIENT_ID:}
            client-secret: ${GOOGLE_CLIENT_SECRET:}
```

---

## 📝 Git & 커밋 규칙

### 브랜치 전략

**현재 작업 브랜치**: `claude/claude-md-mi2ia491tkdgq37y-014xfZKsGr3vRbuWmzEWVTYQ`

### 커밋 메시지 컨벤션 (한국어)

#### 형식
```
<타입>: <제목>

<본문> (선택사항)

<푸터> (선택사항)
```

#### 타입
- `feat`: 새로운 기능 추가
- `fix`: 버그 수정
- `refactor`: 코드 리팩토링 (기능 변경 없음)
- `docs`: 문서 수정
- `test`: 테스트 코드 추가/수정
- `chore`: 빌드 설정, 패키지 관리 등
- `style`: 코드 포맷팅 (세미콜론 등)
- `perf`: 성능 개선

#### 예시
```
feat: 로드맵 생성 API 구현

- RoadmapController에 POST /roadmaps 엔드포인트 추가
- RoadmapGenerationService에 약점 분석 알고리즘 구현
- 주차별 커리큘럼 생성 로직 추가

Closes #123
```

```
fix: 사용자 동기화 시 중복 데이터 저장 문제 해결

- UserSolvedProblem 엔티티에 unique constraint 추가
- 동기화 로직에서 중복 체크 로직 개선
```

```
refactor: Value Object 패턴 도입으로 타입 안전성 개선

- Email, ProblemDifficulty, SolvedAcHandle을 Value Class로 변환
- 관련 엔티티 및 DTO 수정
```

### 커밋 전 체크리스트
- [ ] 관련 코드를 먼저 읽고 구현했는가?
- [ ] Kotlin 컨벤션을 준수했는가?
- [ ] 보안 취약점이 없는가? (하드코딩된 비밀키, SQL Injection 등)
- [ ] 문서를 업데이트했는가? (API명세.md, 개발진행계획.md)
- [ ] 커밋 메시지를 한국어로 작성했는가?

### 사용자에게 커밋 메시지 제안 방법

```markdown
다음 변경사항을 커밋할 준비가 되었습니다:

**파일 변경사항**:
- domain/entity/Roadmap.kt (추가)
- application/service/RoadmapApplicationService.kt (추가)
- presentation/controller/RoadmapController.kt (추가)

**추천 커밋 메시지**:
```
feat: 로드맵 생성 API 구현

- RoadmapController에 POST /roadmaps 엔드포인트 추가
- RoadmapGenerationService에 약점 분석 알고리즘 구현
- 주차별 커리큘럼 생성 로직 추가
```

커밋하시겠습니까?
```

---

## ⚙️ 환경 설정

### 프로필 (Profiles)

| 프로필 | 용도 | DDL Auto | 테스트 데이터 |
|--------|------|----------|---------------|
| `local` | 로컬 개발 (IntelliJ) | `create-drop` | ✅ 자동 생성 |
| `docker` | Docker 환경 | `create-drop` | ✅ 자동 생성 |
| `prod` | 프로덕션 | `validate` | ❌ |

### 환경 변수

**필수 환경 변수**:
```bash
# JWT 설정
JWT_SECRET=your-secret-key-here
JWT_EXPIRATION=3600000

# Google OAuth
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret

# 데이터베이스
DATABASE_URL=jdbc:postgresql://localhost:5432/algoroadmap
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=password

# OpenAI (향후)
OPENAI_API_KEY=your-openai-api-key
```

### 데이터베이스 연결

#### 로컬 개발
```bash
# Docker Compose로 PostgreSQL 실행
cd /home/user/AiReport
./docker/dev-up.sh

# 또는
docker-compose -f docker-compose.dev.yml up -d
```

#### 연결 정보
- Host: `localhost`
- Port: `5432`
- Database: `algoroadmap`
- Username: `postgres`
- Password: `password`

### 애플리케이션 실행

#### IntelliJ에서 실행
1. `presentation/src/main/kotlin/com/algoroadmap/AlgoroadmapApplication.kt` 실행
2. 프로필: `local`

#### Docker로 실행
```bash
docker-compose up --build
```

### Swagger UI 접속
```
http://localhost:8080/api/v1/swagger-ui.html
```

---

## 🚀 자주 사용하는 명령어

### Gradle 빌드

```bash
# 전체 빌드
./gradlew build

# 테스트 제외 빌드
./gradlew build -x test

# 특정 모듈만 빌드
./gradlew :presentation:build

# 클린 빌드
./gradlew clean build

# 실행 가능한 JAR 생성
./gradlew :presentation:bootJar
```

### Docker

```bash
# 개발 환경 (DB만)
./docker/dev-up.sh

# 전체 스택 실행
docker-compose up --build

# 백그라운드 실행
docker-compose up -d

# 로그 확인
docker-compose logs -f app

# 중지
docker-compose down

# 볼륨까지 삭제
docker-compose down -v
```

### 데이터베이스

```bash
# PostgreSQL 접속
docker exec -it algoroadmap-postgres psql -U postgres -d algoroadmap

# 테이블 목록 확인
\dt

# 특정 테이블 조회
SELECT * FROM users;

# 스키마 확인
\d users
```

---

## 📚 참고 문서

### 프로젝트 문서 위치

| 문서 | 경로 | 설명 |
|------|------|------|
| **기획안** | `/home/user/AiReport/markdown/기획안.md` | 서비스 기획 및 요구사항 |
| **API 명세** | `/home/user/AiReport/markdown/API명세.md` | REST API 상세 명세 |
| **개발 가이드라인** | `/home/user/AiReport/markdown/개발가이드라인.md` | CTO 관점의 개발 원칙 |
| **OAuth 테스트 가이드** | `/home/user/AiReport/markdown/OAuth-테스트-가이드.md` | Google OAuth 테스트 방법 |
| **와이어프레임** | `/home/user/AiReport/markdown/와이어프레임.md` | UI/UX 설계 |
| **개발 진행 계획** | `/home/user/AiReport/개발진행계획.md` | 개발 일정 및 진행 상황 |

### 외부 API 문서

| API | 문서 URL |
|-----|----------|
| **solved.ac API** | https://solvedac.github.io/unofficial-documentation/ |
| **Google OAuth 2.0** | https://developers.google.com/identity/protocols/oauth2 |
| **OpenAI API** | https://platform.openai.com/docs |

---

## 🎯 작업 시 주의사항 요약

### ✅ DO (해야 할 것)

1. **의사결정 시 사용자 확인**: 애매한 사항은 무조건 사용자에게 질문
2. **관련 코드 먼저 읽기**: 구현 전 반드시 관련 코드 조사
3. **커밋 단위로 보고**: 작업을 작은 단위로 나누어 보고
4. **문서 최신화**: 변경사항을 관련 문서에 즉시 반영
5. **Kotlin 관용구 사용**: Data Class, Sealed Class, Extension Function 등
6. **타입 안전성 유지**: Value Object 패턴, Null Safety
7. **Clean Architecture 준수**: 의존성 방향 엄수
8. **보안 주의**: 하드코딩 금지, 입력 검증, SQL Injection 방지

### ❌ DON'T (하지 말아야 할 것)

1. **커밋 직접 실행 금지**: 커밋 메시지만 제안, 실제 커밋은 사용자가 수행
2. **빌드/테스트 직접 실행 금지**: 사용자에게 실행 요청
3. **추측으로 진행 금지**: 불확실하면 반드시 질문
4. **Java 스타일 코드 금지**: Kotlin 관용구 적극 사용
5. **비밀키 로그 출력 금지**: 민감 정보 노출 주의
6. **문자열 연결 쿼리 금지**: JPA 쿼리 또는 QueryDSL 사용

---

## 📞 추가 도움이 필요한 경우

- **기획 관련**: `/home/user/AiReport/markdown/기획안.md` 참조
- **API 설계**: `/home/user/AiReport/markdown/API명세.md` 참조
- **아키텍처 패턴**: `/home/user/AiReport/markdown/개발가이드라인.md` 참조
- **진행 상황**: `/home/user/AiReport/개발진행계획.md` 참조

---

**마지막 업데이트**: 2025-11-17
**작성자**: AI Assistant (Claude)
**버전**: 1.0.0
