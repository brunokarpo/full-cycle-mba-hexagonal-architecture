package nom.brunokarpo.drugstore.application.usecases

interface UnitUseCase<OUTPUT> {
	fun execute(): OUTPUT
}