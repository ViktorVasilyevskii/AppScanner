import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId
import com.vasilevskii.appdangerscanner.core.domain.RiskLevel
import com.vasilevskii.appdangerscanner.core.domain.Severity
import com.vasilevskii.appdangerscanner.core.domain.toWeight
import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.domain.engine.RiskEngine
import com.vasilevskii.appdangerscanner.domain.rules.RiskRule
import com.vasilevskii.appdangerscanner.domain.rules.RulesProvider
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class RiskEngineTest {

    companion object {
        @JvmStatic
        fun riskLevelList() = listOf(
            0.8 to RiskLevel.CRITICAL,
            0.6 to RiskLevel.HIGH,
            0.35 to RiskLevel.MEDIUM,
            0.15 to RiskLevel.LOW,
            0.0 to RiskLevel.SAFE
        )
    }



    private fun factor(
        probability: Double,
        severity: Severity = Severity.HIGH,
        id: RiskId = RiskId.PERMISSION,
        category: RiskCategory = RiskCategory.PERMISSIONS
    ): RiskFactor {
        return RiskFactor(
            id = id,
            category = category,
            probability = probability,
            impact = ImpactLevel(
                severity = severity,
            )
        )
    }

    private fun factorWithEffectiveRisk(value: Double): RiskFactor {
        val severity = Severity.HIGH
        val weight = severity.toWeight()

        return factor(
            probability = value / weight,
            severity = severity
        )
    }

    private class FakeRule(
        private val factors: List<RiskFactor>
    ) : RiskRule {
        override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> = factors
    }

    private class FakeRulesProvider(
        private val riskRules: List<RiskRule>
    ) : RulesProvider
    {
        override fun getRules(): List<RiskRule> = riskRules
    }

    @ParameterizedTest
    @MethodSource("riskLevelList")
    fun riskLevelMappingShouldBeCorrect(case: Pair<Double, RiskLevel>) {
        val (riskLevel, expectedLevel) = case

        val engine = RiskEngine(
            FakeRulesProvider(
                listOf(FakeRule(listOf(factorWithEffectiveRisk(riskLevel))))
            )
        )

        val result = engine.evaluate(TestDataFactory.appInfoDetails())

        assertEquals(expectedLevel, result.level)
    }

    @Test
    fun shouldReturnSafeWhenNoFactors() {
        val riskRule = mockk<RiskRule>()
        val rulesProvider = mockk<RulesProvider>()

        every { rulesProvider.getRules() } returns listOf(riskRule)
        every { riskRule.evaluate(any()) } returns emptyList()

        val riskEngine = RiskEngine(rulesProvider)

        val result = riskEngine.evaluate(mockk())

        assertEquals(0.0, result.probability)
        assertEquals(RiskLevel.SAFE, result.level)
        assertTrue(result.factors.isEmpty())
    }

    @Test
    fun shouldTakeMaxRiskFromFactors() {
        val riskFactors = listOf(
            factorWithEffectiveRisk(0.35),
            factorWithEffectiveRisk(0.8),
            factorWithEffectiveRisk(0.6)
        )

        val riskEngine = RiskEngine(
            FakeRulesProvider(
                listOf(FakeRule(riskFactors))
            )
        )

        val result = riskEngine.evaluate(TestDataFactory.appInfoDetails())

        assertEquals(0.8, result.probability)
    }

    @Test
    fun shouldCombineFactorsFromMultipleRules() {

        val rule1 = FakeRule(listOf(factorWithEffectiveRisk(0.2)))
        val rule2 = FakeRule(listOf(factorWithEffectiveRisk(0.5)))

        val riskEngine = RiskEngine(
            FakeRulesProvider(listOf(rule1, rule2))
        )

        val result = riskEngine.evaluate(TestDataFactory.appInfoDetails())

        assertEquals(2, result.factors.size)
    }

    @Test
    fun shouldReturnCorrectLevelForMediumRisk() {
        val riskEngine = RiskEngine(
            FakeRulesProvider(
                listOf(FakeRule(listOf(factorWithEffectiveRisk(0.35))))
            )
        )

        val result = riskEngine.evaluate(TestDataFactory.appInfoDetails())

        assertAll(
            { assertEquals(0.35, result.probability) },
            { assertEquals(RiskLevel.MEDIUM, result.level) }
        )
    }

    @Test
    fun shouldHandleZeroRiskCorrectly() {
        val riskEngine = RiskEngine(
            FakeRulesProvider(
                listOf(FakeRule(listOf(factorWithEffectiveRisk(0.0))))
            )
        )

        val result = riskEngine.evaluate(TestDataFactory.appInfoDetails())

        assertAll(
            { assertEquals(0.0, result.probability) },
            { assertEquals(RiskLevel.SAFE, result.level) }
        )
    }

    @Test
    fun shouldHandleMaximumRiskCorrectly() {
        val riskEngine = RiskEngine(
            FakeRulesProvider(
                listOf(FakeRule(listOf(factorWithEffectiveRisk(1.0))))
            )
        )

        val result = riskEngine.evaluate(TestDataFactory.appInfoDetails())

        assertAll(
            { assertEquals(1.0, result.probability) },
            { assertEquals(RiskLevel.CRITICAL, result.level) }
        )
    }
}