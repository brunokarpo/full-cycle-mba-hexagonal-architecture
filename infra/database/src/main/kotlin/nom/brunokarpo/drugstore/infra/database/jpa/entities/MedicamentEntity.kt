package nom.brunokarpo.drugstore.infra.database.jpa.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import nom.brunokarpo.drugstore.domain.Medicament
import nom.brunokarpo.drugstore.domain.MedicamentStatus
import java.util.UUID

@Entity
@Table(name = "medicament")
class MedicamentEntity {
	@Id
	lateinit var id: UUID

	@Column(name = "name")
	lateinit var name: String

	@Column(name = "status")
	lateinit var status: String

	fun toDomain(): Medicament {
		return Medicament.create(
			id = this.id,
			name = this.name,
			status = MedicamentStatus.valueOf(this.status)
		)
	}
}