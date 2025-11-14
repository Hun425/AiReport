package com.algoroadmap.infrastructure.config

import com.algoroadmap.domain.entity.*
import com.algoroadmap.domain.vo.*
import com.algoroadmap.infrastructure.persistence.*
import jakarta.annotation.PostConstruct
import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.stereotype.Component
import java.time.LocalDateTime

/**
 * 개발/테스트 환경에서 초기 데이터를 자동으로 생성하는 컴포넌트
 *
 * application.yml에서 app.dev.init-test-data=true 설정 시에만 동작
 */
@Component
@ConditionalOnProperty(
    name = ["app.dev.init-test-data"],
    havingValue = "true",
    matchIfMissing = false
)
class TestDataInitializer(
    private val userRepository: UserJpaRepository,
    private val problemRepository: ProblemJpaRepository,
    private val userSolvedProblemRepository: UserSolvedProblemJpaRepository,
    private val companyRepository: CompanyJpaRepository
) {

    private val logger = LoggerFactory.getLogger(TestDataInitializer::class.java)

    @PostConstruct
    @Transactional
    fun initializeTestData() {
        logger.info("🚀 테스트 데이터 초기화 시작...")

        try {
            // 1. 테스트 사용자 생성
            createTestUsers()

            // 2. 추가 문제 데이터 생성
            createTestProblems()

            // 3. 사용자별 풀이 기록 생성
            createUserSolvedProblems()

            logger.info("✅ 테스트 데이터 초기화 완료!")
            logTestDataSummary()

        } catch (e: Exception) {
            logger.error("❌ 테스트 데이터 초기화 실패: ${e.message}", e)
        }
    }

    private fun createTestUsers() {
        val testUsers = listOf(
            createTestUser(
                email = "test1@example.com",
                handle = "test_user_1",
                googleId = "test_google_id_1",
                solvedClass = 5,
                solvedCount = 150,
                rank = 1500,
                plan = SubscriptionPlan.FREE
            ),
            createTestUser(
                email = "test2@example.com",
                handle = "test_user_2",
                googleId = "test_google_id_2",
                solvedClass = 3,
                solvedCount = 80,
                rank = 5000,
                plan = SubscriptionPlan.PREMIUM
            ),
            createTestUser(
                email = "premium@example.com",
                handle = "premium_user",
                googleId = "test_google_id_3",
                solvedClass = 7,
                solvedCount = 300,
                rank = 500,
                plan = SubscriptionPlan.PREMIUM
            ),
            createTestUser(
                email = "newbie@example.com",
                handle = "newbie_user",
                googleId = "test_google_id_4",
                solvedClass = 1,
                solvedCount = 10,
                rank = 50000,
                plan = SubscriptionPlan.FREE
            )
        )

        testUsers.forEach { user ->
            // Handle로 중복 체크 (unique constraint)
            if (!userRepository.existsBySolvedAcHandle(user.solvedAcHandle?.value ?: "")) {
                userRepository.save(user)
                logger.info("👤 테스트 사용자 생성: ${user.email?.value} (${user.solvedAcHandle?.value})")
            }
        }
    }

    private fun createTestUser(
        email: String,
        handle: String,
        googleId: String,
        solvedClass: Int,
        solvedCount: Int,
        rank: Int,
        plan: SubscriptionPlan
    ): User {
        return User(
            googleId = googleId,
            email = Email(email),
            solvedAcHandle = SolvedAcHandle(handle),
            profileImageUrl = "https://via.placeholder.com/150",
            solvedAcClass = solvedClass,
            solvedCount = solvedCount,
            rank = rank,
            lastSyncedAt = LocalDateTime.now().minusDays(1),
            subscriptionPlan = plan,
            dailyReviewUsed = 0,
            createdAt = LocalDateTime.now().minusDays(30),
            updatedAt = LocalDateTime.now()
        )
    }

    private fun createTestProblems() {
        val testProblems = listOf(
            Problem(
                id = 9999L,
                title = "[테스트] 간단한 구현 문제",
                difficulty = ProblemDifficulty("Bronze 2"),
                tags = mutableSetOf("구현", "시뮬레이션")
            ),
            Problem(
                id = 9998L,
                title = "[테스트] DP 기초 문제",
                difficulty = ProblemDifficulty("Silver 3"),
                tags = mutableSetOf("DP", "수학")
            ),
            Problem(
                id = 9997L,
                title = "[테스트] 그래프 탐색 문제",
                difficulty = ProblemDifficulty("Gold 4"),
                tags = mutableSetOf("그래프 탐색", "BFS", "DFS")
            ),
            Problem(
                id = 9996L,
                title = "[테스트] 고급 알고리즘 문제",
                difficulty = ProblemDifficulty("Platinum 5"),
                tags = mutableSetOf("세그먼트 트리", "고급 자료구조")
            )
        )

        testProblems.forEach { problem ->
            if (!problemRepository.existsById(problem.id)) {
                problemRepository.save(problem)
                logger.info("🧩 테스트 문제 생성: ${problem.title} (${problem.difficulty?.value})")
            }
        }
    }

    private fun createUserSolvedProblems() {
        // Handle로 사용자 찾기
        val user1 = userRepository.findBySolvedAcHandle("test_user_1") ?: return
        val user2 = userRepository.findBySolvedAcHandle("test_user_2") ?: return

        // 기존 문제들에 대한 풀이 기록
        val problemIds = listOf(1000L, 2748L, 1463L, 9999L, 9998L)

        problemIds.forEach { problemId ->
            val problem = problemRepository.findById(problemId).orElse(null)
            if (problem != null) {
                // user1의 풀이 기록 (Repository로 중복 체크)
                if (userSolvedProblemRepository.findByUserIdAndProblemId(user1.id, problemId) == null) {
                    val solvedProblem1 = UserSolvedProblem(
                        user = user1,
                        problem = problem,
                        solvedAt = LocalDateTime.now().minusDays((1..30).random().toLong()),
                    )
                    userSolvedProblemRepository.save(solvedProblem1)
                }

                // user2의 풀이 기록 (50% 확률, Repository로 중복 체크)
                if (userSolvedProblemRepository.findByUserIdAndProblemId(user2.id, problemId) == null && Math.random() > 0.5) {
                    val solvedProblem2 = UserSolvedProblem(
                        user = user2,
                        problem = problem,
                        solvedAt = LocalDateTime.now().minusDays((1..20).random().toLong()),
                    )
                    userSolvedProblemRepository.save(solvedProblem2)
                }
            }
        }

        logger.info("📚 사용자 풀이 기록 생성 완료")
    }

    private fun logTestDataSummary() {
        val userCount = userRepository.count()
        val problemCount = problemRepository.count()
        val companyCount = companyRepository.count()

        logger.info("=".repeat(50))
        logger.info("📊 테스트 데이터 요약:")
        logger.info("   👥 사용자: ${userCount}명")
        logger.info("   🧩 문제: ${problemCount}개")
        logger.info("   🏢 회사: ${companyCount}개")
        logger.info("=".repeat(50))
        logger.info("🔑 테스트 계정 정보:")
        logger.info("   1. test_user_1 (Free, Class 5)")
        logger.info("   2. test_user_2 (Premium, Class 3)")
        logger.info("   3. premium_user (Premium, Class 7)")
        logger.info("   4. newbie_user (Free, Class 1)")
        logger.info("=".repeat(50))
    }
}