package nom.brunokarpo.drugstore.domain.events

import nom.brunokarpo.drugstore.domain.ReplacementOrder
import nom.brunokarpo.drugstore.domain.commons.Event
import java.time.ZonedDateTime
import java.util.UUID

class ReplacementOrderGenerated (
	private val replacementOrder: ReplacementOrder
) : Event {

	override val aggregateId: UUID
		get() = replacementOrder.drugstore.id
	override val version: Long
		get() = 1L
	override val occurredOn: ZonedDateTime
		get() = replacementOrder.createdAt

	val id = replacementOrder.id
	val medicamentId = replacementOrder.medicament.id
	val quantity = replacementOrder.quantity


}