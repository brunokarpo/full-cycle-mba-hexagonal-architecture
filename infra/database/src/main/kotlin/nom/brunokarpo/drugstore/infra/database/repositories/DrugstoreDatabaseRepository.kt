package nom.brunokarpo.drugstore.infra.database.repositories

import nom.brunokarpo.drugstore.application.repositories.DrugstoreRepository
import nom.brunokarpo.drugstore.application.repositories.exceptions.DrugstoreNotFoundException
import nom.brunokarpo.drugstore.domain.Drugstore
import nom.brunokarpo.drugstore.infra.database.jpa.repository.DrugstoreJpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class DrugstoreDatabaseRepository(
	private val jpaRepository: DrugstoreJpaRepository
) : DrugstoreRepository {
	override fun ofId(drugstoreId: UUID): Drugstore {
		return jpaRepository.findById(drugstoreId)
			.orElseThrow { DrugstoreNotFoundException() }
			.toDomain()
	}
}