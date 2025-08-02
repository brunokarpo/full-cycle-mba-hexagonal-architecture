package nom.brunokarpo.drugstore.application.usecases

interface UnitUseCase<INPUT> {

	fun execute(input: INPUT)
}