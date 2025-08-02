package nom.brunokarpo.drugstore.infra.http.gateways.responses

data class MedicamentAvailabilityResponse(
	val medicamentId: String,
	val available: Boolean,
)
