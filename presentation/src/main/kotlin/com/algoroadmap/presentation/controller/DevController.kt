package com.algoroadmap.presentation.controller

import com.algoroadmap.domain.service.TokenService
import com.algoroadmap.infrastructure.persistence.UserJpaRepository
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.web.bind.annotation.*

/**
 * 개발/테스트 전용 컨트롤러
 *
 * 프로덕션 환경에서는 비활성화됨
 */
@RestController
@RequestMapping("/dev")
@Tag(name = "개발/테스트", description = "개발 및 테스트 전용 API (프로덕션 환경에서는 비활성화)")
@ConditionalOnProperty(
    name = ["app.dev.enabled"],
    havingValue = "true",
    matchIfMissing = true  // 기본값 true (개발환경 기본 활성화)
)
class DevController(
    private val tokenService: TokenService,
    private val userRepository: UserJpaRepository
) {

    @PostMapping("/token")
    @Operation(
        summary = "테스트용 JWT 토큰 생성",
        description = """
            테스트를 위한 JWT 토큰을 즉시 생성합니다.

            **사용법:**
            1. 이 API를 호출하여 JWT 토큰을 받습니다
            2. Swagger 상단의 'Authorize' 버튼을 클릭합니다
            3. 받은 토큰을 'Bearer {token}' 형식으로 입력합니다
            4. 이제 모든 인증이 필요한 API를 테스트할 수 있습니다!

            **주의:** 이 API는 개발/테스트 환경에서만 사용 가능합니다.
        """
    )
    @ApiResponses([
        ApiResponse(responseCode = "200", description = "토큰 생성 성공"),
        ApiResponse(responseCode = "404", description = "사용자를 찾을 수 없음"),
        ApiResponse(responseCode = "500", description = "토큰 생성 실패")
    ])
    fun generateTestToken(
        @Parameter(description = "사용자 ID (기본값: 1)", example = "1")
        @RequestParam(defaultValue = "1") userId: Long,

        @Parameter(description = "solved.ac 핸들 (기본값: test_user_1)", example = "test_user_1")
        @RequestParam(defaultValue = "test_user_1") handle: String
    ): TokenResponse {

        // 사용자 존재 확인 (선택사항)
        val userExists = userRepository.existsById(userId)

        val token = tokenService.generateToken(userId, handle)

        return TokenResponse(
            token = token,
            userId = userId,
            handle = handle,
            userExists = userExists,
            message = if (userExists) "기존 사용자의 토큰이 생성되었습니다." else "가상 사용자의 토큰이 생성되었습니다.",
            usage = "Bearer $token"
        )
    }

    @GetMapping("/users")
    @Operation(
        summary = "테스트용 사용자 목록 조회",
        description = "현재 등록된 테스트 사용자들의 목록을 조회합니다."
    )
    @ApiResponses([
        ApiResponse(responseCode = "200", description = "사용자 목록 조회 성공")
    ])
    fun getTestUsers(): TestUsersResponse {
        val users = userRepository.findAll().map { user ->
            TestUserInfo(
                id = user.id,
                email = user.email?.value ?: "N/A",
                handle = user.solvedAcHandle?.value ?: "N/A",
                solvedAcClass = user.solvedAcClass,
                solvedCount = user.solvedCount,
                subscriptionPlan = user.subscriptionPlan.name,
                lastSyncedAt = user.lastSyncedAt?.toString() ?: "N/A"
            )
        }

        return TestUsersResponse(
            users = users,
            total = users.size,
            message = "테스트용 사용자 ${users.size}명을 조회했습니다."
        )
    }

    @PostMapping("/token/user/{userId}")
    @Operation(
        summary = "특정 사용자의 JWT 토큰 생성",
        description = "특정 사용자 ID로 JWT 토큰을 생성합니다. 해당 사용자가 존재하지 않으면 오류를 반환합니다."
    )
    @ApiResponses([
        ApiResponse(responseCode = "200", description = "토큰 생성 성공"),
        ApiResponse(responseCode = "404", description = "사용자를 찾을 수 없음")
    ])
    fun generateTokenForUser(
        @Parameter(description = "사용자 ID", example = "1")
        @PathVariable userId: Long
    ): TokenResponse {
        val user = userRepository.findById(userId)
            .orElseThrow { RuntimeException("사용자를 찾을 수 없습니다: $userId") }

        val token = tokenService.generateToken(user.id, user.solvedAcHandle?.value ?: "unknown")

        return TokenResponse(
            token = token,
            userId = user.id,
            handle = user.solvedAcHandle?.value ?: "unknown",
            userExists = true,
            message = "사용자 ${user.email?.value}의 토큰이 생성되었습니다.",
            usage = "Bearer $token"
        )
    }

    @GetMapping("/info")
    @Operation(
        summary = "개발 환경 정보",
        description = "현재 개발 환경의 설정 및 데이터 상태를 조회합니다."
    )
    fun getDevInfo(): DevInfoResponse {
        val userCount = userRepository.count()

        return DevInfoResponse(
            environment = "development",
            userCount = userCount.toInt(),
            features = listOf(
                "JWT 토큰 즉시 생성",
                "테스트 데이터 자동 초기화",
                "API 인증 우회 가능",
                "Swagger Bearer Token 지원"
            ),
            apiEndpoints = listOf(
                "/dev/token - JWT 토큰 생성",
                "/dev/users - 테스트 사용자 목록",
                "/dev/token/user/{id} - 특정 사용자 토큰 생성",
                "/dev/info - 개발 환경 정보"
            ),
            message = "개발 환경이 활성화되어 있습니다. 테스트를 시작하세요!"
        )
    }
}

/**
 * JWT 토큰 응답 DTO
 */
data class TokenResponse(
    val token: String,
    val userId: Long,
    val handle: String,
    val userExists: Boolean,
    val message: String,
    val usage: String
)

/**
 * 테스트 사용자 정보 DTO
 */
data class TestUserInfo(
    val id: Long,
    val email: String,
    val handle: String,
    val solvedAcClass: Int,
    val solvedCount: Int,
    val subscriptionPlan: String,
    val lastSyncedAt: String
)

/**
 * 테스트 사용자 목록 응답 DTO
 */
data class TestUsersResponse(
    val users: List<TestUserInfo>,
    val total: Int,
    val message: String
)

/**
 * 개발 환경 정보 응답 DTO
 */
data class DevInfoResponse(
    val environment: String,
    val userCount: Int,
    val features: List<String>,
    val apiEndpoints: List<String>,
    val message: String
)