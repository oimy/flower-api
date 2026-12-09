package soia.flower.domain.service.studio

import soia.flower.domain.service.studio.values.ApplicationCreation

interface ApplicationStudioService {

    fun create(creation: ApplicationCreation)

}