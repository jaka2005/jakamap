package funn.j2k.jakamap

data class DtoMapping<E : Any>(
    val constructor: (Map<FieldMapping<E, Any?>, Any?>) -> E,
    val params: List<FieldMapping<E, Any?>>,
)

data class FieldMapping<E : Any, V>(
    val rawName: String,
    val constructorName: String,
    val getter: (E) -> V,
)
