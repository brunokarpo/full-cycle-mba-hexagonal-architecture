package nom.brunokarpo.drugstores.infra.database.repositories

import nom.brunokarpo.drugstore.application.repositories.ReplacementOrderRepository
import nom.brunokarpo.drugstore.domain.ReplacementOrder
import nom.brunokarpo.drugstore.domain.ReplacementOrderStatus
import nom.brunokarpo.drugstores.infra.database.DatabaseConfigurationTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.context.jdbc.Sql
import java.time.ZonedDateTime
import java.util.UUID

class ReplacementOrderDatabaseRepositoryTest : DatabaseConfigurationTest() {

	@Autowired
	private lateinit var repository: ReplacementOrderRepository

	@Autowired
	private lateinit var jdbcTemplate: JdbcTemplate

	@Test
	@Sql(scripts = ["/load-drugstores.sql", "/load-medicaments.sql"], executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
	fun `should save replacement order`() {
		// given
		val replacementOrderId = UUID.randomUUID()
		val drugstoreId = UUID.fromString("66849432-143e-41ac-8876-ac6b65b0709b")
		val medicamentId = UUID.fromString("f77b7cc9-bd3e-478d-908e-3577591098b3")
		val createdAt = ZonedDateTime.now()
		val quantity = 30

		// when
		val replacementOrder = ReplacementOrder.create(replacementOrderId, medicamentId, drugstoreId,
			quantity, ReplacementOrderStatus.REQUESTED, createdAt)
		repository.save(replacementOrder)

		// then
		jdbcTemplate.query("SELECT * FROM replacement_order WHERE id = '$replacementOrderId'") { rs, _ ->
			assertEquals(replacementOrderId.toString(), rs.getString("id") )
			assertEquals(drugstoreId.toString(), rs.getString("drugstore_id"))
			assertEquals(medicamentId.toString(), rs.getString("medicament_id") )
			assertEquals(quantity, rs.getInt("quantity"))
			assertEquals(ReplacementOrderStatus.REQUESTED.name, rs.getString("status"))
		}

	}
}