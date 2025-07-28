package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.commons.AggregationRoot
import java.time.ZonedDateTime
import java.util.UUID

class ReplacementOrder private constructor(
	override val id: UUID,
	val medicamentId: UUID,
	val drugstoreId: UUID,
	val quantity: Int,
	val status: ReplacementOrderStatus,
	val createdAt: ZonedDateTime
) : AggregationRoot() {

	companion object {
		fun create(id: UUID = UUID.randomUUID(),
				   medicament: Medicament,
				   drugstore: Drugstore,
				   quantity: Int,
				   status: ReplacementOrderStatus = ReplacementOrderStatus.REQUESTED,
				   createdAt: ZonedDateTime = ZonedDateTime.now()
		): ReplacementOrder {
			return create(id, medicament.id, drugstore.id, quantity, status, createdAt)
		}

		fun create(id: UUID = UUID.randomUUID(),
		           medicamentId: UUID,
		           drugstoreId: UUID,
		           quantity: Int,
		           status: ReplacementOrderStatus = ReplacementOrderStatus.REQUESTED,
		           createdAt: ZonedDateTime = ZonedDateTime.now()
		): ReplacementOrder {
			return ReplacementOrder(id, medicamentId, drugstoreId, quantity, status, createdAt)
		}
	}

}