package nom.brunokarpo.drugstores.infra.database

import nom.brunokarpo.drugstore.infra.database.DatabaseConfiguration
import nom.brunokarpo.drugstores.infra.database.configurations.ContainersInitializer
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ContextConfiguration

@SpringBootTest(
	webEnvironment = SpringBootTest.WebEnvironment.NONE,
	classes = [DatabaseConfiguration::class]
)
@ContextConfiguration(initializers = [ContainersInitializer::class])
class DatabaseConfigurationTest {

	@Test
	fun initContexts() {
	}
}