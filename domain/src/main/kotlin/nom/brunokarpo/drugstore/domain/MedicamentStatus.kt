package nom.brunokarpo.drugstore.domain

enum class MedicamentStatus {
	COMMON,
	CONTROLLED,
	DISCONTINUED;

	fun isControlled(): Boolean {
		return this == CONTROLLED
	}

	fun isDiscontinued(): Boolean {
		return this == DISCONTINUED
	}
}