package nom.brunokarpo.drugstore.infra.database.repositories

import nom.brunokarpo.drugstore.application.repositories.MedicamentRepository
import nom.brunokarpo.drugstore.application.repositories.exceptions.MedicamentNotFoundException
import nom.brunokarpo.drugstore.domain.Medicament
import nom.brunokarpo.drugstore.infra.database.jpa.repository.MedicamentJpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class MedicamentDatabaseRepository(
	private val jpaRepository: MedicamentJpaRepository
) : MedicamentRepository {

	override fun ofId(medicamentId: UUID): Medicament {
		return jpaRepository.findById(medicamentId)
			.orElseThrow { MedicamentNotFoundException() }
			.toDomain()
	}
}