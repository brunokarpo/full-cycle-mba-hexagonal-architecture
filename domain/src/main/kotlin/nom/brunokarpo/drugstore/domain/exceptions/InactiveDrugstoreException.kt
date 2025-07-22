package nom.brunokarpo.drugstore.domain.exceptions

class InactiveDrugstoreException : RuntimeException(
	"This drugstore is inactive",
	null,
	true,
	false
)