package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.events.ReplacementOrderGenerated
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class DrugstoreTest {

	@Test
	fun `should generate a replacement order request`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)

		val replacementOrder = drugstore.requestReplacement(medicament, 10)

		assertEquals(replacementOrder.drugstore, drugstore)
		assertEquals(replacementOrder.medicament, medicament)
		assertEquals(replacementOrder.quantity, 10)
		assertEquals(replacementOrder.status, ReplacementOrderStatus.REQUESTED)
	}

	@Test
	fun `should generate the event ReplacementOrderGenerated when replacement order is requested`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)

		val replacementOrder = drugstore.requestReplacement(medicament, 10)

		assertEquals(1, drugstore.events.size)
		val event = drugstore.events.first()
		assertTrue(event is ReplacementOrderGenerated)

		(event as ReplacementOrderGenerated).apply {
			assertEquals(drugstore.id, this.aggregateId)
			assertEquals(1, this.version)
			assertEquals(medicament.id, this.medicamentId)
			assertEquals(replacementOrder.id, this.id)
			assertEquals(10, this.quantity)
		}
	}
}