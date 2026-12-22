package soia.flower.infra.database.dolphin.application.enums

enum class VolumeSourceType {
    CONFIG_MAP,
    SECRET,
    EMPTY_DIR,
    PERSISTENT_VOLUME_CLAIM
}