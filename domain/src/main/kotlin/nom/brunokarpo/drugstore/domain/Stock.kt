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
}