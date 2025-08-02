package nom.brunokarpo.drugstore.infra.http.configurations

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "distribution.center")
data class DistributionCenterProperties(
	val url: String = "http://localhost:5000/distribution-center/"
)