package soia.flower.infra.database.dolphin.application

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ApplicationRepository : JpaRepository<ApplicationEntity, Long> {

    @Query(
        """
        select a
        from ApplicationEntity a
        left join fetch a.deployment
        left join fetch a.project
        where a.srl = :srl
    """
    )
    fun findBySrlFetchEager(srl: Long): ApplicationEntity?

    @Query(
        """
        select a
        from ApplicationEntity a
        left join fetch a.deployment
        left join fetch a.project
        where a.name = :name
    """
    )
    fun findByNameFetchEager(name: String): ApplicationEntity?

    @Query(
        """
        select a
        from ApplicationEntity a
        left join fetch a.deployment
        left join fetch a.project
    """
    )
    fun findAllFetchEager(): List<ApplicationEntity>

}