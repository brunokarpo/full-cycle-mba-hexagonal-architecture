package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.commons.Entity
import java.util.UUID

class Stock private constructor(override val id: UUID) : Entity {

	private lateinit var items: MutableSet<Item>

	companion object {
		fun create(
			id: UUID = UUID.randomUUID(),
			items: Set<Item> = setOf(),
		): Stock = Stock(id).apply {
			this.items = items.toMutableSet()
		}
	}

	fun addMedicament(medicament: Medicament, quantity: Int) {
		items.firstOrNull {
			it.medicament.id == medicament.id
		}?.addQuantity(quantity) ?: items.add(
			Item.create(
				medicament = medicament,
				quantity = quantity
			)
		)
	}

	fun getMedicamentQuantity(medicamentId: UUID): Int {
		return items.firstOrNull {
			it.medicament.id == medicamentId
		}?.quantity ?: 0
	}
}