
package com.naol.bot

class StrategyEngine {

    data class TestResult(
        val success: Boolean,
        val message: String
    )

    fun validateCode(code: String): TestResult {

        if (code.isBlank()) {
            return TestResult(
                false,
                "Code is empty"
            )
        }

        if (code.length > 100_000) {
            return TestResult(
                false,
                "Code is too long"
            )
        }

        return TestResult(
            true,
            "Code validation passed"
        )
    }

    fun runTest(code: String): TestResult {

        val validation = validateCode(code)

        if (!validation.success) {
            ErrorConsole.error(validation.message)
            return validation
        }

        return try {
            ErrorConsole.log("Strategy test started")

            // Safe simulation only.
            // User code is not executed as arbitrary Kotlin.

            val lines = code.lines().size

            val result = TestResult(
                true,
                "Test completed. Lines: $lines"
            )

            ErrorConsole.log(result.message)

            result

        } catch (e: Exception) {

            val message = e.message ?: "Unknown error"

            ErrorConsole.error(message)

            TestResult(
                false,
                message
            )
        }
    }
}
