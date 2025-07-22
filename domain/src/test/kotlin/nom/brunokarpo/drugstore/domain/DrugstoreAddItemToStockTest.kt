package nom.brunokarpo.drugstore.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class DrugstoreAddItemToStockTest {

	@Test
	fun `should add medicament to stock`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)
		val expectedQuantity = 10

		drugstore.addMedicamentToStock(medicament, 10)
		val result = drugstore.getMedicamentQuantity(medicament.id)

		assertEquals(expectedQuantity, result)
	}

	@Test
	fun `should return 0 if medicament does not exists on drugstore stock`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament", status = MedicamentStatus.COMMON)

		val result = drugstore.getMedicamentQuantity(medicament.id)

		assertEquals(0, result)
	}

	@Test
	fun `should return the total medicament on stock`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament = Medicament.create(name = "medicament1", status = MedicamentStatus.COMMON)

		drugstore.addMedicamentToStock(medicament, 10)
		drugstore.addMedicamentToStock(medicament, 15)

		val result = drugstore.getMedicamentQuantity(medicament.id)

		assertEquals(25, result)
	}

	@Test
	fun `should not sum different medicaments`() {
		val drugstore = Drugstore.create(status = DrugstoreStatus.ACTIVE)
		val medicament1 = Medicament.create(name = "medicament1", status = MedicamentStatus.COMMON)
		val medicament2 = Medicament.create(name = "medicament2", status = MedicamentStatus.COMMON)

		drugstore.addMedicamentToStock(medicament1, 10)
		drugstore.addMedicamentToStock(medicament2, 15)

		val result1 = drugstore.getMedicamentQuantity(medicament1.id)
		val result2 = drugstore.getMedicamentQuantity(medicament2.id)

		assertEquals(10, result1)
		assertEquals(15, result2)
	}
}