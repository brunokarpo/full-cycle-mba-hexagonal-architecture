package nom.brunokarpo.drugstore.infra.http

import org.springframework.boot.autoconfigure.EnableAutoConfiguration
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration

@EnableAutoConfiguration
@ComponentScan
@ConfigurationPropertiesScan
@Configuration
class HttpConfiguration {
}