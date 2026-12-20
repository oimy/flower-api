package soia.flower.domain.service.studio

import soia.flower.domain.service.studio.values.ApplicationCreation

interface ApplicationArgumentService {

    fun makeDefaultCreation(
        name: String,
        namespace: String,
        comment: String,
        version: String,
        replicaCount: Int,
        internalPort: Short,
        externalPort: Short,
        projectName: String,
        projectOwner: String,
        projectBranch: String,
        dockerfilePath: String,
        entrypoints: List<String>,
        args: List<String>,
    ):
        ApplicationCreation

}