package nom.brunokarpo.drugstore.application.repositories

import nom.brunokarpo.drugstore.application.repositories.exceptions.DrugstoreNotFoundException
import nom.brunokarpo.drugstore.domain.Drugstore
import java.util.UUID

interface DrugstoreRepository {

	@Throws(DrugstoreNotFoundException::class)
	fun ofId(drugstoreId: UUID): Drugstore
}