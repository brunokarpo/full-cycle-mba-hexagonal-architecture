package nom.brunokarpo.drugstore.domain.exceptions

class InvalidMedicamentQuantityException()
	: RuntimeException("Invalid medicament quantity. Max allowed: 500", null, true, false)