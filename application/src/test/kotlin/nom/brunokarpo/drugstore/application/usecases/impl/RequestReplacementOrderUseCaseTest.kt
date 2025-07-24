package nom.brunokarpo.drugstore.application.usecases.impl

import io.mockk.every
import io.mockk.mockk
import io.mockk.verifyAll
import nom.brunokarpo.drugstore.application.gateways.DistributionCenterGateway
import nom.brunokarpo.drugstore.application.gateways.EventNotifier
import nom.brunokarpo.drugstore.application.repositories.DrugstoreRepository
import nom.brunokarpo.drugstore.application.repositories.MedicamentRepository
import nom.brunokarpo.drugstore.application.repositories.ReplacementOrderRepository
import nom.brunokarpo.drugstore.application.repositories.exceptions.DrugstoreNotFoundException
import nom.brunokarpo.drugstore.application.repositories.exceptions.MedicamentNotFoundException
import nom.brunokarpo.drugstore.application.usecases.exceptions.MedicamentNotAvailableInDistributionCenterException
import nom.brunokarpo.drugstore.domain.Drugstore
import nom.brunokarpo.drugstore.domain.Medicament
import nom.brunokarpo.drugstore.domain.ReplacementOrder
import nom.brunokarpo.drugstore.domain.events.ReplacementOrderGenerated
import nom.brunokarpo.drugstore.domain.exceptions.AggregationRootException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.UUID

class RequestReplacementOrderUseCaseTest {

	private lateinit var drugstoreRepository: DrugstoreRepository
	private lateinit var medicamentRepository: MedicamentRepository
	private lateinit var replacementOrderRepository: ReplacementOrderRepository
	private lateinit var distributionCenterGateway: DistributionCenterGateway
	private lateinit var eventNotifier: EventNotifier

	private lateinit var useCase: RequestReplacementOrderUseCase

	@BeforeEach
	fun setUp() {
		drugstoreRepository = mockk(relaxed = true)
		medicamentRepository = mockk(relaxed = true)
		replacementOrderRepository = mockk(relaxed = true)
		distributionCenterGateway = mockk(relaxed = true)
		eventNotifier = mockk(relaxed = true)
		useCase = RequestReplacementOrderUseCase(
			drugstoreRepository = drugstoreRepository,
			medicamentRepository = medicamentRepository,
			replacementOrderRepository = replacementOrderRepository,
			distributionCenterGateway = distributionCenterGateway,
			eventNotifier = eventNotifier
		)
	}

	@Test
	fun `should generate replacement order when medicament is available in distribution center`() {
		// given
		val drugstoreId = UUID.randomUUID()
		val medicamentId = UUID.randomUUID()
		val quantity = 30

		val medicamentMock = mockk<Medicament>()
		every { medicamentRepository.ofId(medicamentId) } returns medicamentMock

		val replacementOrder = mockk<ReplacementOrder>(relaxed = true)
		val replacementOrderGeneratedEvent = mockk<ReplacementOrderGenerated>()
		val drugstoreMock = mockk<Drugstore>(relaxed = true) {
			every {events} returns listOf(replacementOrderGeneratedEvent)
			every { requestReplacement(medicamentMock, quantity) } returns replacementOrder
		}
		every { drugstoreRepository.ofId(drugstoreId) } returns drugstoreMock

		every {
			distributionCenterGateway.isMedicamentAvailable(medicamentId, quantity)
		} returns true

		// when
		val input = RequestReplacementOrderUseCase.Input(
			drugstoreId = drugstoreId,
			medicamentId = medicamentId,
			quantity = 30
		)
		useCase.execute(input)

		// then
		verifyAll {
			// save a generated replacement order
			replacementOrderRepository.save(replacementOrder)
			// notify replacement order generation
			eventNotifier.notify(replacementOrderGeneratedEvent)
		}
	}

	@Test
	fun `should not generate replacement order whe medicament is not available in distribution center`() {
		// given
		val drugstoreId = UUID.randomUUID()
		val medicamentId = UUID.randomUUID()

		every {
			distributionCenterGateway.isMedicamentAvailable(medicamentId, any())
		} returns false

		// when
		val input = RequestReplacementOrderUseCase.Input(
			drugstoreId = drugstoreId,
			medicamentId = medicamentId,
			quantity = 30
		)

		val exception = assertThrows<MedicamentNotAvailableInDistributionCenterException> {
			useCase.execute(input)
		}

		// then
		assertEquals("Medicament not available in distribution center", exception.message)
	}

	@Test
	fun `should throws exception when drugstore does not exists on repository`() {
		// given
		val drugstoreId = UUID.randomUUID()
		val medicamentId = UUID.randomUUID()
		val quantity = 30

		every {
			distributionCenterGateway.isMedicamentAvailable(medicamentId, quantity)
		} returns true

		every { drugstoreRepository.ofId(drugstoreId) } throws DrugstoreNotFoundException()

		// when
		val input = RequestReplacementOrderUseCase.Input(
			drugstoreId = drugstoreId,
			medicamentId = medicamentId,
			quantity = 30
		)
		assertThrows<DrugstoreNotFoundException> {
			useCase.execute(input)
		}
	}

	@Test
	fun `should throws exception when medicament does not exists on repository`() {
		// given
		val drugstoreId = UUID.randomUUID()
		val medicamentId = UUID.randomUUID()
		val quantity = 30

		val drugstoreMock = mockk<Drugstore>(relaxed = true)
		every { drugstoreRepository.ofId(drugstoreId) } returns drugstoreMock
		every { medicamentRepository.ofId(medicamentId) } throws MedicamentNotFoundException()

		every {
			distributionCenterGateway.isMedicamentAvailable(medicamentId, quantity)
		} returns true

		// when
		val input = RequestReplacementOrderUseCase.Input(
			drugstoreId = drugstoreId,
			medicamentId = medicamentId,
			quantity = 30
		)
		assertThrows<MedicamentNotFoundException> {
			useCase.execute(input)
		}
	}

	@Test
	fun `should throw exception when drugstores request replacement order throws aggregation exception`() {
		// given
		val drugstoreId = UUID.randomUUID()
		val medicamentId = UUID.randomUUID()
		val quantity = 30
		val aggregationRootExceptionMessage = "message"

		val medicamentMock = mockk<Medicament>()
		every { medicamentRepository.ofId(medicamentId) } returns medicamentMock

		val aggregationException = object : AggregationRootException(aggregationRootExceptionMessage) {}
		val drugstoreMock = mockk<Drugstore>(relaxed = true) {
			every { requestReplacement(medicamentMock, quantity) } throws aggregationException
		}
		every { drugstoreRepository.ofId(drugstoreId) } returns drugstoreMock

		every {
			distributionCenterGateway.isMedicamentAvailable(medicamentId, quantity)
		} returns true

		// when
		val input = RequestReplacementOrderUseCase.Input(
			drugstoreId = drugstoreId,
			medicamentId = medicamentId,
			quantity = 30
		)

		val exception = assertThrows<AggregationRootException> {
			useCase.execute(input)
		}

		assertEquals(aggregationRootExceptionMessage, exception.message)
	}
}