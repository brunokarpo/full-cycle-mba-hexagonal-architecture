package nom.brunokarpo.drugstore.application.usecases

interface NullaryUseCase<OUTPUT> {
	fun execute(): OUTPUT
}