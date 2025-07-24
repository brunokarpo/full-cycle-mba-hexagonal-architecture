package nom.brunokarpo.drugstore.application.usecases

interface NullabilityUseCase<INPUT> {

	fun execute(input: INPUT)
}