package nom.brunokarpo.drugstore.domain

enum class DrugstoreStatus {
	ACTIVE,
	INACTIVE;

	fun isInactive() = this == INACTIVE
}