package nom.brunokarpo.drugstore.domain.exceptions

class InvalidControlledMedicamentQuantityException()
	: AggregationRootException("There are more than 20 units of this controlled medicament on stock")