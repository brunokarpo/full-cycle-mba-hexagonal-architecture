package nom.brunokarpo.drugstore.infra.http.configurations

import org.springframework.boot.web.client.RestTemplateBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestTemplate

@Configuration
class RestTemplateConfiguration(
	private val restTemplateBuilder: RestTemplateBuilder,
	private val distributionCenterProperties: DistributionCenterProperties
) {

	@Bean
	fun restTemplate(): RestTemplate {
		return restTemplateBuilder
			.rootUri(distributionCenterProperties.url)
			.build()
	}
}