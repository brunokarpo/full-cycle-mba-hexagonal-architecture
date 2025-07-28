package nom.brunokarpo.drugstore.infra.database.jpa.repository

import nom.brunokarpo.drugstore.infra.database.jpa.entities.DrugstoreEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface DrugstoreJpaRepository : JpaRepository<DrugstoreEntity, UUID>