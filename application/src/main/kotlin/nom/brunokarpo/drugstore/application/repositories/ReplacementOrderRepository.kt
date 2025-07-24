package nom.brunokarpo.drugstore.application.repositories

import nom.brunokarpo.drugstore.domain.ReplacementOrder

interface ReplacementOrderRepository {

	fun save(replacementOrder: ReplacementOrder)
}