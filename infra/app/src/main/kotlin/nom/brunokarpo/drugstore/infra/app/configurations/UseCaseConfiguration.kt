package nom.brunokarpo.drugstore.infra.app.configurations

import nom.brunokarpo.drugstore.application.gateways.DistributionCenterGateway
import nom.brunokarpo.drugstore.application.gateways.EventNotifier
import nom.brunokarpo.drugstore.application.repositories.DrugstoreRepository
import nom.brunokarpo.drugstore.application.repositories.MedicamentRepository
import nom.brunokarpo.drugstore.application.repositories.ReplacementOrderRepository
import nom.brunokarpo.drugstore.application.usecases.impl.RequestReplacementOrderUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class UseCaseConfiguration {

	@Bean
	fun requestReplacementOrderUseCase(
		drugstoreRepository: DrugstoreRepository,
		medicamentRepository: MedicamentRepository,
		replacementOrderRepository: ReplacementOrderRepository,
		distributionCenterGateway: DistributionCenterGateway,
		eventNotifier: EventNotifier
	): RequestReplacementOrderUseCase {
		return RequestReplacementOrderUseCase(
			drugstoreRepository = drugstoreRepository,
			medicamentRepository = medicamentRepository,
			replacementOrderRepository = replacementOrderRepository,
			distributionCenterGateway = distributionCenterGateway,
			eventNotifier = eventNotifier
		)
	}

}