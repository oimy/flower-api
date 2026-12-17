package soia.flower.infra.database.dolphin.build.enums

enum class BuildStep {
    DOWNLOAD,
    BUILD,
    PUSH,
    DONE,
    ERROR
}