package nom.brunokarpo.drugstore.infra.database.jpa.repository

import nom.brunokarpo.drugstore.infra.database.jpa.entities.ReplacementOrderEntity
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ReplacementOrderJpaRepository : CrudRepository<ReplacementOrderEntity, UUID>