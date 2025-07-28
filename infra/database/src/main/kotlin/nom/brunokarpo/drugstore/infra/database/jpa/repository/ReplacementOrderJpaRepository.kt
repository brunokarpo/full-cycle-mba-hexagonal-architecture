package nom.brunokarpo.drugstore.infra.database.jpa.repository

import nom.brunokarpo.drugstore.infra.database.jpa.entities.ReplacementOrderEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ReplacementOrderJpaRepository : JpaRepository<ReplacementOrderEntity, UUID>