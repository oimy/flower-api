package soia.flower.infra.database.dolphin.deploy.enums

enum class DeployStep {
    WAITING,
    RUNNING,
    FAILED,
    UNKNOWN,
    CONTAINER_CREATING,
    CRASH_LOOP_BACK_OFF,
    IMAGE_PULL_BACK_OFF
}