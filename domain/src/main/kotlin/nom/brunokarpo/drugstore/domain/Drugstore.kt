package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.commons.AggregationRoot
import nom.brunokarpo.drugstore.domain.events.ReplacementOrderGenerated
import nom.brunokarpo.drugstore.domain.exceptions.InactiveDrugstoreException
import nom.brunokarpo.drugstore.domain.exceptions.InvalidMedicamentQuantityException
import nom.brunokarpo.drugstore.domain.exceptions.MaxReplacementRequestReachedException
import java.time.LocalDate
import java.util.UUID

class Drugstore private constructor(
	override val id: UUID,
) : AggregationRoot() {

	lateinit var status: DrugstoreStatus
		private set

	private lateinit var stock: Stock

	companion object {
		fun create(id: UUID = UUID.randomUUID(),
		           status: DrugstoreStatus,
				   stock: Stock = Stock.create()): Drugstore {
			return Drugstore(id).apply {
				this.status = status
				this.stock = stock
			}
		}
	}

	fun requestReplacement(medicament: Medicament, quantity: Int): ReplacementOrder {
		if (status.isInactive()) {
			throw InactiveDrugstoreException()
		}
		if (quantity > 500) {
			throw InvalidMedicamentQuantityException()
		}
		validateMaxRequestsPerDay()
		val replacementOrder = ReplacementOrder.create(medicament = medicament, quantity = quantity, drugstore = this)
		this.recordEvent(ReplacementOrderGenerated(replacementOrder))
		return replacementOrder
	}

	private fun validateMaxRequestsPerDay() {
		events.filter { it is ReplacementOrderGenerated }
			.count { it.occurredOn.toLocalDate().isEqual(LocalDate.now()) }
			.takeIf { it >= 3 }
			?.run { throw MaxReplacementRequestReachedException() }
	}

	fun addMedicamentToStock(medicament: Medicament, quantity: Int) {
		stock.addMedicament(medicament, quantity)
	}

	fun getMedicamentQuantity(medicamentId: UUID): Int {
		return stock.getMedicamentQuantity(medicamentId)
	}
}