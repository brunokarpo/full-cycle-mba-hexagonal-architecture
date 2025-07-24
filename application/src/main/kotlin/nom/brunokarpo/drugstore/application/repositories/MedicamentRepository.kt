package nom.brunokarpo.drugstore.application.repositories

import nom.brunokarpo.drugstore.domain.Medicament
import java.util.UUID

interface MedicamentRepository {

	fun ofId(medicamentId: UUID): Medicament?
}