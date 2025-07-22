package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.commons.AggregationRoot
import java.util.UUID

class ReplacementOrder private constructor(
	override val id: UUID,
	val medicament: Medicament,
	val drugstore: Drugstore,
	val quantity: Int,
	val status: ReplacementOrderStatus
) : AggregationRoot() {

}