package nom.brunokarpo.drugstore.infra.database.jpa.repository

import nom.brunokarpo.drugstore.infra.database.jpa.entities.DrugstoreEntity
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface DrugstoreJpaRepository : CrudRepository<DrugstoreEntity, UUID>