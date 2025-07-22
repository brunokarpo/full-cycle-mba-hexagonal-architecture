package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.commons.AggregationRoot
import java.util.UUID

class Drugstore private constructor(
	override val id: UUID,
) : AggregationRoot() {

	lateinit var status: DrugstoreStatus
		private set

	private lateinit var stock: Stock

	companion object {
		fun create(id: UUID,
		           status: DrugstoreStatus,
				   stock: Stock = Stock.create()): Drugstore {
			return Drugstore(id).apply {
				this.status = status
				this.stock = stock
			}
		}
	}
}