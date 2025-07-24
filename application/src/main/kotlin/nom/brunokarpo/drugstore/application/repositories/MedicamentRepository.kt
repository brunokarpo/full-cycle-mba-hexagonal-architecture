package nom.brunokarpo.drugstore.application.repositories

import nom.brunokarpo.drugstore.application.repositories.exceptions.MedicamentNotFoundException
import nom.brunokarpo.drugstore.domain.Medicament
import java.util.UUID

interface MedicamentRepository {

	@Throws(MedicamentNotFoundException::class)
	fun ofId(medicamentId: UUID): Medicament
}