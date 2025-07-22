package nom.brunokarpo.drugstore.domain.commons

abstract class AggregationRoot() : Entity {
	var events: List<Event> = listOf()
		private set

	protected fun recordEvent(event: Event) {
		this.events = this.events.plus(event)
	}
}