package nom.brunokarpo.drugstore.application.usecases.impl

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import nom.brunokarpo.drugstore.application.repositories.DrugstoreRepository
import nom.brunokarpo.drugstore.application.gateways.DistributionCenterGateway
import nom.brunokarpo.drugstore.application.repositories.MedicamentRepository
import nom.brunokarpo.drugstore.application.usecases.exceptions.MedicamentNotAvailableInDistributionCenterException
import nom.brunokarpo.drugstore.domain.Drugstore
import nom.brunokarpo.drugstore.domain.Medicament
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.UUID

class RequestReplacementOrderUseCaseTest {

	private lateinit var drugstoreRepository: DrugstoreRepository
	private lateinit var medicamentRepository: MedicamentRepository
	private lateinit var distributionCenterGateway: DistributionCenterGateway

	private lateinit var useCase: RequestReplacementOrderUseCase

	@BeforeEach
	fun setUp() {
		drugstoreRepository = mockk(relaxed = true)
		medicamentRepository = mockk(relaxed = true)
		distributionCenterGateway = mockk(relaxed = true)
		useCase = RequestReplacementOrderUseCase(
			drugstoreRepository = drugstoreRepository,
			medicamentRepository = medicamentRepository,
			distributionCenterGateway = distributionCenterGateway
		)
	}

	@Test
	fun `should generate replacement order when medicament is available in distribution center`() {
		// given
		val drugstoreId = UUID.randomUUID()
		val medicamentId = UUID.randomUUID()
		val quantity = 30

		val drugstoreMock = mockk<Drugstore>(relaxed = true)
		every { drugstoreRepository.ofId(drugstoreId) } returns drugstoreMock
		val medicamentMock = mockk<Medicament>()
		every { medicamentRepository.ofId(medicamentId) } returns medicamentMock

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
		verify(exactly = 1) { drugstoreMock.requestReplacement(medicamentMock, quantity) }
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
}