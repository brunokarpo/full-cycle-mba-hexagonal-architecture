package nom.brunokarpo.drugstore.infra.database.jpa.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import nom.brunokarpo.drugstore.domain.Drugstore
import nom.brunokarpo.drugstore.domain.DrugstoreStatus
import java.util.UUID

@Entity
@Table(name = "drugstore")
class DrugstoreEntity {

	@Id
	@Column(name = "id")
	lateinit var id: UUID

	@Column(name = "status")
	lateinit var status: String

	fun toDomain(): Drugstore {
		return Drugstore.create(
			id = this.id,
			status = DrugstoreStatus.valueOf(this.status)
		)
	}
}
