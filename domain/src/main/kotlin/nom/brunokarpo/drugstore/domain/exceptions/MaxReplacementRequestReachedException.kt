package nom.brunokarpo.drugstore.domain.exceptions

class MaxReplacementRequestReachedException : RuntimeException(
	"Max replacement request per day reached",
	null,
	true,
	false
) {
}