package nom.brunokarpo.drugstore.infra.messaging.events

import nom.brunokarpo.drugstore.application.gateways.EventNotifier
import nom.brunokarpo.drugstore.domain.commons.Event
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class EventNotifierDummy : EventNotifier {
	private val logger = LoggerFactory.getLogger(EventNotifierDummy::class.java)

	override fun notify(event: Event) {
		logger.info("Event received: {}", event)
	}
}