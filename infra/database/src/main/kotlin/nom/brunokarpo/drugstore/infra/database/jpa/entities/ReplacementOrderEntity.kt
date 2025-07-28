package nom.brunokarpo.drugstore.infra.database.jpa.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import nom.brunokarpo.drugstore.domain.ReplacementOrder
import java.time.ZonedDateTime
import java.util.UUID

@Entity
@Table(name = "replacement_order")
class ReplacementOrderEntity {

	@Id
	lateinit var id: UUID

	@Column(name = "drugstore_id")
	lateinit var drugstoreId: UUID

	@Column(name = "medicament_id")
	lateinit var medicamentId: UUID

	@Column(name = "quantity")
	var quantity: Int = 0

	@Column(name = "status")
	lateinit var status: String

	@Column(name = "created_at")
	lateinit var createdAt: ZonedDateTime

	companion object {
		fun fromDomain(replacementOrder: ReplacementOrder): ReplacementOrderEntity {
			return ReplacementOrderEntity().apply {
				this.id = replacementOrder.id
				this.drugstoreId = replacementOrder.drugstoreId
				this.medicamentId = replacementOrder.medicamentId
				this.quantity = replacementOrder.quantity
				this.createdAt = replacementOrder.createdAt
				this.status = replacementOrder.status.name
			}
		}
	}
}