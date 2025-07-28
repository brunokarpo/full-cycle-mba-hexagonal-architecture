package nom.brunokarpo.drugstore.domain

import nom.brunokarpo.drugstore.domain.events.ReplacementOrderGenerated
import nom.brunokarpo.drugstore.domain.exceptions.InactiveDrugstoreException
import nom.brunokarpo.drugstore.domain.exceptions.InvalidControlledMedicamentQuantityException
import nom.brunokarpo.drugstore.domain.exceptions.InvalidMedicamentQuantityException
import nom.brunokarpo.drugstore.domain.exceptions.MaxReplacementRequestReachedException
import nom.brunokarpo.drugstore.domain.exceptions.MedicamentDiscontinuedException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.junit.jupiter.api.assertThrows

class DrugstoreRequestReplacementTest {

	@Test
	fun `should generate a replacement order request`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)

		val replacementOrder = drugstore.requestReplacement(medicament, 10)

		assertEquals(replacementOrder.drugstoreId, drugstore.id)
		assertEquals(replacementOrder.medicamentId, medicament.id)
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

	@Test
	fun `should not generate replacement order if quantity is above 500`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)

		val exception = assertThrows<InvalidMedicamentQuantityException> {
			drugstore.requestReplacement(medicament, 501)
		}

		assertEquals("Invalid medicament quantity. Max allowed: 500", exception.message)
	}

	@Test
	fun `should not allow generate replacement order if drugstore status is INACTIVE`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.INACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)

		val exception = assertThrows<InactiveDrugstoreException> {
			drugstore.requestReplacement(medicament, 10)
		}

		assertEquals("This drugstore is inactive", exception.message)
	}

	@Test
	fun `should not request more than 3 replacement orders in the same day`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)

		drugstore.requestReplacement(medicament, 10)
		drugstore.requestReplacement(medicament, 10)
		drugstore.requestReplacement(medicament, 10)

		val exception = assertThrows<MaxReplacementRequestReachedException> {
			drugstore.requestReplacement(medicament, 10)
		}

		assertEquals("Max replacement request per day reached", exception.message)
	}

	@Test
	fun `should not request controlled medicament when there is more than 20 on stock`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.CONTROLLED)

		drugstore.addMedicamentToStock(medicament, 21)

		val exception = assertThrows<InvalidControlledMedicamentQuantityException> {
			drugstore.requestReplacement(medicament, 10)
		}

		assertEquals("There are more than 20 units of this controlled medicament on stock", exception.message)
	}

	@Test
	fun `should allow request controlled medicament when there is less than 20 on stock`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.CONTROLLED)

		drugstore.addMedicamentToStock(medicament, 19)

		val replacementOrder = drugstore.requestReplacement(medicament, 10)

		assertNotNull(replacementOrder)
	}

	@Test
	fun `should not allow request replacement order to discontinued medicament`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.DISCONTINUED)

		val exception = assertThrows<MedicamentDiscontinuedException> {
			drugstore.requestReplacement(medicament, 10)
		}

		assertEquals("This medicament is discontinued", exception.message)
	}
}