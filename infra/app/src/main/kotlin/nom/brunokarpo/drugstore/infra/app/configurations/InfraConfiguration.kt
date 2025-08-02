package nom.brunokarpo.drugstore.infra.app.configurations

import nom.brunokarpo.drugstore.infra.database.DatabaseConfiguration
import nom.brunokarpo.drugstore.infra.http.HttpConfiguration
import nom.brunokarpo.drugstore.infra.messaging.MessagingConfiguration
import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration

@Configuration
@ComponentScan(basePackageClasses = [
	DatabaseConfiguration::class,
	HttpConfiguration::class,
	MessagingConfiguration::class]
)
class InfraConfiguration