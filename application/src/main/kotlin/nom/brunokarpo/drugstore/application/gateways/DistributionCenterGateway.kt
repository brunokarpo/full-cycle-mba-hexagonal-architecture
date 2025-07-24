package nom.brunokarpo.drugstore.application.gateways

import java.util.UUID

interface DistributionCenterGateway {

	fun isMedicamentAvailable(medicamentId: UUID, quantity: Int): Boolean
}