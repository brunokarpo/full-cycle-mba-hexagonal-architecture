package nom.brunokarpo.drugstore.application.repositories.exceptions

class MedicamentNotFoundException : RuntimeException(
	"Medicament not found",
	null,
	true,
	false
)