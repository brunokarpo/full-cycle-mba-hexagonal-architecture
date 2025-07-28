package nom.brunokarpo.drugstore.infra.database.repositories

import nom.brunokarpo.drugstore.application.repositories.ReplacementOrderRepository
import nom.brunokarpo.drugstore.domain.ReplacementOrder
import nom.brunokarpo.drugstore.infra.database.jpa.entities.ReplacementOrderEntity
import nom.brunokarpo.drugstore.infra.database.jpa.repository.ReplacementOrderJpaRepository
import org.springframework.stereotype.Repository

@Repository
class ReplacementOrderDatabaseRepository(
	private val jpaRepository: ReplacementOrderJpaRepository
) : ReplacementOrderRepository {

	override fun save(replacementOrder: ReplacementOrder) {
		jpaRepository.save(ReplacementOrderEntity.fromDomain(replacementOrder))
	}
}