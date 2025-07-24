package nom.brunokarpo.drugstore.application.usecases.exceptions

class MedicamentNotAvailableInDistributionCenterException : RuntimeException(
	"Medicament not available in distribution center",
	null,
	true,
	false
)