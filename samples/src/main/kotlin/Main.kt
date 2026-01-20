package funn.j2k.samples

import funn.j2k.jakamap.Mapping

fun main() {
    val map = mutableMapOf<String, Any?>()
    val mapping = Mapping(
        valueSource = { key -> map[key] },
        sourceTarget = { key, value -> map[key] = value }
    )

    mapping.toParams(TestRecord(69, "six"))
    println(mapping.toDto(TestDataClass::class))
    println(map)
}