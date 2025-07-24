package nom.brunokarpo.drugstore.domain.exceptions

import nom.brunokarpo.drugstore.domain.commons.AggregationRoot

abstract class AggregationRootException(
	aggregateRoot: AggregationRoot,
	message: String,
	cause: Throwable? = null
) : RuntimeException(
	"Aggregation Root ${aggregateRoot.javaClass.name} exception: $message",
	cause,
	true,
	false
)