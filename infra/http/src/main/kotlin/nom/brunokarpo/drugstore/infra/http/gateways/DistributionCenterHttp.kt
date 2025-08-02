package nom.brunokarpo.drugstore.infra.http.gateways

import nom.brunokarpo.drugstore.application.gateways.DistributionCenterGateway
import nom.brunokarpo.drugstore.infra.http.gateways.responses.MedicamentAvailabilityResponse
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate
import java.util.UUID

@Component
class DistributionCenterHttp(
	private val restTemplate: RestTemplate
) : DistributionCenterGateway {
	override fun isMedicamentAvailable(medicamentId: UUID, quantity: Int): Boolean {
		return restTemplate.getForEntity("/{medicamentId}?qtd={quantity}", MedicamentAvailabilityResponse::class.java, medicamentId, quantity)
			.body?.available ?: false
	}
}