package nom.brunokarpo.drugstore.domain.commons

import java.time.ZonedDateTime
import java.util.UUID

interface Event {
	val aggregateId: UUID
	val version: Long
    val occurredOn: ZonedDateTime
}