package nom.brunokarpo.drugstore.domain.exceptions

class MedicamentDiscontinuedException : RuntimeException(
        "This medicament is discontinued",
        null,
        true,
        false
) {
}