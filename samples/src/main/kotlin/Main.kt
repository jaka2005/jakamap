package funn.j2k.samples

import funn.j2k.jakamap.toDto
import funn.j2k.jakamap.toParams

fun main() {
    val map = mutableMapOf<String, Any?>()
    toParams(
        TestRecord(69, "six"),
        sourceTarget = { key, value -> map[key] = value }
    )
    println(toDto(
        TestRecord::class.java,
        valueSource = { key -> map[key] }
    ))
    println(map)
}