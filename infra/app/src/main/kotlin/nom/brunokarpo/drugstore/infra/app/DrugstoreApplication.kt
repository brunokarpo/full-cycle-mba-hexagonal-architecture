package nom.brunokarpo.drugstore.infra.app

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DrugstoreApplication

fun main(args: Array<String>) {
	runApplication<DrugstoreApplication>(*args)
}