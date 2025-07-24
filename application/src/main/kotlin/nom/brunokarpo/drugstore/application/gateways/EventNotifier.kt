package nom.brunokarpo.drugstore.application.gateways

import nom.brunokarpo.drugstore.domain.commons.Event

interface EventNotifier {

	fun notify(event: Event)

}