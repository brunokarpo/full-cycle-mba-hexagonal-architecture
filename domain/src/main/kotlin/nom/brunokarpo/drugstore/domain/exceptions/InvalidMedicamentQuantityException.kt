package nom.brunokarpo.drugstore.domain.exceptions

class InvalidMedicamentQuantityException()
	: AggregationRootException("Invalid medicament quantity. Max allowed: 500")