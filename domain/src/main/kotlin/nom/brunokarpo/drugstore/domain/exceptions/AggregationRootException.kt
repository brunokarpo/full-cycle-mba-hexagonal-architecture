package nom.brunokarpo.drugstore.domain.exceptions

abstract class AggregationRootException(
	message: String,
	cause: Throwable? = null
) : RuntimeException(
	message,
	cause,
	true,
	false
)