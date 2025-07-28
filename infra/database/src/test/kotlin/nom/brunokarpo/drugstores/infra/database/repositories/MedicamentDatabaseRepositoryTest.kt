package nom.brunokarpo.drugstores.infra.database.repositories

import nom.brunokarpo.drugstore.application.repositories.MedicamentRepository
import nom.brunokarpo.drugstore.application.repositories.exceptions.MedicamentNotFoundException
import nom.brunokarpo.drugstore.domain.MedicamentStatus
import nom.brunokarpo.drugstores.infra.database.DatabaseConfigurationTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.jdbc.Sql
import java.util.UUID

class MedicamentDatabaseRepositoryTest: DatabaseConfigurationTest() {

	@Autowired
	private lateinit var repository: MedicamentRepository

	@Test
	@Sql("/load-medicaments.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
	fun `should load medicament by id`() {
		// given
		val medicamentId = UUID.fromString("f77b7cc9-bd3e-478d-908e-3577591098b3")
		val medicamentName = "Paracetamol"
		val medicamentStatus = MedicamentStatus.COMMON

		// when
		val medicament = repository.ofId(medicamentId)

		// then
		medicament.apply {
			assertNotNull(this)
			assertEquals(medicamentId, this.id)
			assertEquals(medicamentName, this.name)
			assertEquals(medicamentStatus, this.status)
		}
	}

	@Test
	fun `should throw medicament not found exception when id does not existis`() {
		// given
		val medicamentId = UUID.fromString("aae6b81d-d92d-415b-99c1-cf722bb44f03")

		// when
		val exception = assertThrows<MedicamentNotFoundException> { repository.ofId(medicamentId) }

		// then
		assertEquals("Medicament not found", exception.message)
	}
}