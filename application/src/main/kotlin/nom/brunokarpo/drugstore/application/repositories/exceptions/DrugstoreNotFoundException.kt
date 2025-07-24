package nom.brunokarpo.drugstore.application.repositories.exceptions

class DrugstoreNotFoundException : RuntimeException(
	"Drugstore not found",
	null,
	true,
	false
)