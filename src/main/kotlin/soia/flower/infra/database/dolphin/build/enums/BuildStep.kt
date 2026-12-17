package soia.flower.infra.database.dolphin.build.enums

enum class BuildStep {
    PENDING,
    DOWNLOAD,
    BUILD,
    PUSH,
    DONE,
    ERROR
}