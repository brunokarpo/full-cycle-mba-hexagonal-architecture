package nom.brunokarpo.drugstore.domain.exceptions

class InvalidControlledMedicamentQuantityException()
	: RuntimeException("There are more than 20 units of this controlled medicament on stock", null, true, false)