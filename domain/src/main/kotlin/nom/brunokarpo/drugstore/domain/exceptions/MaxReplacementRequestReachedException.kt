package nom.brunokarpo.drugstore.domain.exceptions

class MaxReplacementRequestReachedException
	: AggregationRootException("Max replacement request per day reached")