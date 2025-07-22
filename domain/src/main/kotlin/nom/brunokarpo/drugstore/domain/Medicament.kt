package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.commons.AggregationRoot
import java.util.UUID

class Medicament private constructor(
	override val id: UUID,
) : AggregationRoot() {

	lateinit var name: String
		private set
	lateinit var status: MedicamentStatus
		private set


	companion object {
		fun create(id: UUID = UUID.randomUUID(), name: String, status: MedicamentStatus): Medicament {
			return Medicament(id).apply {
				this.name = name
				this.status = status
			}
		}
	}
}