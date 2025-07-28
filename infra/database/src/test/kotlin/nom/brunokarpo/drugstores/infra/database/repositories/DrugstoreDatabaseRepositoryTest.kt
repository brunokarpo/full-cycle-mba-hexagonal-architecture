package nom.brunokarpo.drugstores.infra.database.repositories

import nom.brunokarpo.drugstore.application.repositories.DrugstoreRepository
import nom.brunokarpo.drugstore.application.repositories.exceptions.DrugstoreNotFoundException
import nom.brunokarpo.drugstore.domain.DrugstoreStatus
import nom.brunokarpo.drugstores.infra.database.DatabaseConfigurationTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.assertThrows
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.jdbc.Sql
import java.util.UUID

class DrugstoreDatabaseRepositoryTest : DatabaseConfigurationTest() {

	@Autowired
	private lateinit var repository: DrugstoreRepository

	@Test
	@Sql("/load-drugstores.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
	fun `should load drugstore by id`() {
		// given
		val drugstoreId = UUID.fromString("66849432-143e-41ac-8876-ac6b65b0709b")
		val drugstoreStatus = DrugstoreStatus.ACTIVE


		// when
		val drugstore = repository.ofId(drugstoreId)

		// then
		drugstore.apply {
			assertNotNull(this)
			assertEquals(drugstoreId, this.id)
			assertEquals(drugstoreStatus, this.status)
		}
	}

	@Test
	fun `should throws Drugstore not found exception when id does not exists`() {
		// given
		val drugstoreId = UUID.fromString("2975426a-4eb7-41d0-85ef-d5301b767681")

		// when
		val exception = assertThrows<DrugstoreNotFoundException> { repository.ofId(drugstoreId) }

		// then
		assertEquals("Drugstore not found", exception.message)
	}
}