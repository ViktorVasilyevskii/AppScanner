import com.vasilevskii.appdangerscanner.core.domain.RiskId
import com.vasilevskii.appdangerscanner.domain.rules.DebuggableRule
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class DebuggableRuleTest {

    @Test
    fun shouldReturnFactorWhenDebuggable() {
        val debuggableRule = DebuggableRule()
        val appInfoDetails = TestDataFactory.appInfoDetails(debuggable = true)

        val result = debuggableRule.evaluate(appInfoDetails)

        assertFalse(result.isEmpty())
        assertEquals(RiskId.DEBUGGABLE, result.first().id)
    }

    @Test
    fun shouldReturnEmptyWhenNotDebuggable() {
        val debuggableRule = DebuggableRule()
        val appInfoDetails = TestDataFactory.appInfoDetails(debuggable = false)

        val result = debuggableRule.evaluate(appInfoDetails)

        assertTrue(result.isEmpty())
    }
}