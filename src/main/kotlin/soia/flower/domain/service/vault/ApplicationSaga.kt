package soia.flower.domain.service.vault

import org.slf4j.Logger
import org.slf4j.LoggerFactory

class ApplicationSaga {
    private val logger: Logger = LoggerFactory.getLogger(javaClass)
    private val steps = mutableListOf<Step>()

    fun register(action: () -> Unit, rollback: () -> Unit): ApplicationSaga {
        steps.add(Step(action, rollback))
        return this
    }

    fun execute() {
        val successfulSteps = mutableListOf<Step>()
        try {
            for (step in steps) {
                step.action()
                successfulSteps.add(step)
            }
        } catch (e: Exception) {
            logger.error("[Saga] Execution failed. Starting rollback of ${successfulSteps.size} steps.", e)
            successfulSteps.reversed().forEach { step ->
                try {
                    step.rollback()
                } catch (rollbackError: Exception) {
                    logger.error("[Saga] Rollback step failed.", rollbackError)
                }
            }
            throw e
        }
    }

    private class Step(val action: () -> Unit, val rollback: () -> Unit)
}
