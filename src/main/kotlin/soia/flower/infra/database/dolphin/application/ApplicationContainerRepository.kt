package soia.flower.infra.database.dolphin.application

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ApplicationContainerRepository : JpaRepository<ApplicationContainerEntity, Long> {

    @Query(
        """
        select c
        from ApplicationContainerEntity c
        inner join c.deployment d
        where d.application.srl = :applicationSrl
        and c.name in :names
    """
    )
    fun findAllByApplicationSrlAndNameIn(
        applicationSrl: Long,
        names: Collection<String>,
    ): List<ApplicationContainerEntity>

}
