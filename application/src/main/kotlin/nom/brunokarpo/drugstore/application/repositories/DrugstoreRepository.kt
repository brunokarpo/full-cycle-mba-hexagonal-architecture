package nom.brunokarpo.drugstore.application.repositories

import nom.brunokarpo.drugstore.domain.Drugstore
import java.util.UUID

interface DrugstoreRepository {

	fun ofId(drugstoreId: UUID): Drugstore?
}