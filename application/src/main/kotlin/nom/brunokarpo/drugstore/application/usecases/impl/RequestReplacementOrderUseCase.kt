package nom.brunokarpo.drugstore.application.usecases.impl

import nom.brunokarpo.drugstore.application.gateways.DistributionCenterGateway
import nom.brunokarpo.drugstore.application.gateways.EventNotifier
import nom.brunokarpo.drugstore.application.repositories.DrugstoreRepository
import nom.brunokarpo.drugstore.application.repositories.MedicamentRepository
import nom.brunokarpo.drugstore.application.repositories.ReplacementOrderRepository
import nom.brunokarpo.drugstore.application.usecases.NullabilityUseCase
import nom.brunokarpo.drugstore.application.usecases.exceptions.MedicamentNotAvailableInDistributionCenterException
import java.util.UUID

class RequestReplacementOrderUseCase(
	private val drugstoreRepository: DrugstoreRepository,
	private val medicamentRepository: MedicamentRepository,
	private val replacementOrderRepository: ReplacementOrderRepository,
	private val distributionCenterGateway: DistributionCenterGateway,
	private val eventNotifier: EventNotifier
) : NullabilityUseCase<RequestReplacementOrderUseCase.Input> {

	override fun execute(input: Input) {
		val isAvailable = distributionCenterGateway.isMedicamentAvailable(input.medicamentId, input.quantity)
		if (!isAvailable) {
			throw MedicamentNotAvailableInDistributionCenterException()
		}

		val drugstore = drugstoreRepository.ofId(input.drugstoreId)
		val medicament = medicamentRepository.ofId(input.medicamentId)

		val replacementOrder = drugstore.requestReplacement(medicament, input.quantity)

		replacementOrderRepository.save(replacementOrder)
		drugstore.events.forEach { eventNotifier.notify(it) }
	}

	data class Input(val drugstoreId: UUID, val medicamentId: UUID, val quantity: Int)
}