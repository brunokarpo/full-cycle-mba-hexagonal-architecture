package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.commons.Entity
import java.util.UUID

class Item private constructor(
	override val id: UUID,
	val medicament: Medicament,
) : Entity {

	var quantity: Int = 0
		private set

	companion object {
		fun create(
			id: UUID = UUID.randomUUID(),
			medicament: Medicament,
			quantity: Int = 0
		): Item {
			return Item(id, medicament).apply {
				this.quantity = quantity
			}
		}
	}

	fun addQuantity(quantity: Int) {
		this.quantity += quantity
	}
}