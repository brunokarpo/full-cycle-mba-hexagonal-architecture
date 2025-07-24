package nom.brunokarpo.drugstore.application.usecases

interface UseCase<INPUT, OUTPUT> {
	fun execute(input: INPUT): OUTPUT
}