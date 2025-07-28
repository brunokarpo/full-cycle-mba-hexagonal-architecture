package nom.brunokarpo.drugstore.infra.database.jpa.repository

import nom.brunokarpo.drugstore.infra.database.jpa.entities.MedicamentEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface MedicamentJpaRepository : JpaRepository<MedicamentEntity, UUID>