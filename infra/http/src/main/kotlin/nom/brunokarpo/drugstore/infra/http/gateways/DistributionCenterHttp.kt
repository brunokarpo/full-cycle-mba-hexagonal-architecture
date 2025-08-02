package nom.brunokarpo.drugstore.infra.http.gateways

import nom.brunokarpo.drugstore.application.gateways.DistributionCenterGateway
import nom.brunokarpo.drugstore.infra.http.configurations.DistributionCenterProperties
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate
import java.util.UUID

@Component
class DistributionCenterHttp(
	private val restTemplate: RestTemplate,
	private val distributionCenterProperties: DistributionCenterProperties
) : DistributionCenterGateway {
	override fun isMedicamentAvailable(medicamentId: UUID, quantity: Int): Boolean {
		return restTemplate.getForObject(distributionCenterProperties.url + "/{id}/available/{quantity}", Boolean::class.java, medicamentId, quantity) == true
	}
}