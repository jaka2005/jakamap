package funn.j2k.jakamap

import funn.j2k.jakamap.annotations.Name
import kotlin.reflect.KClass
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor
import kotlin.reflect.jvm.javaConstructor

fun interface ValueSource {
    fun get(key: String): Any?
}

fun interface ValueTarget {
    fun set(key: String, value: Any?)
}

open class Mapping(
    private val valueSource: ValueSource,
    private val sourceTarget: ValueTarget,
) {
    @Suppress("UNCHECKED_CAST")
    fun <T : Any> toParams(dto: T) {
        val mappings = MappingCache.getMapping(dto::class, ::mappingBuilder) as DtoMapping<T>
        mappings.params.forEach { mapping -> sourceTarget.set(mapping.rawName, mapping.getter(dto)) }
    }

    fun <T : Any> toDto(cls: KClass<T>): T {
        val mappings = MappingCache.getMapping(cls, ::mappingBuilder)
        val args = mappings.params.associateWith { mapping -> valueSource.get(mapping.rawName) }

        return mappings.constructor.invoke(args)
    }

    protected open fun <E : Any> mappingBuilder(cls: KClass<E>): DtoMapping<E> {
        val constructor: (Array<Any?>) -> E
        val params: List<FieldMapping<E, Any?>>

        if (cls.java.isRecord) {
            try {
                val canonicalConstructor = cls.java.getDeclaredConstructor(
                    *cls.java.recordComponents.map { it.type }.toTypedArray()
                ) ?: throw IllegalArgumentException("Model should have canonical constructor")

                constructor = { args -> canonicalConstructor.newInstance(*args) }
            } catch (exception: NoSuchMethodException) {
                throw IllegalArgumentException("Model should have canonical constructor").initCause(exception)
            }

            params = cls.java.recordComponents.map {
                val rawName = it.getAnnotation(Name::class.java)?.name?.takeIf { it.isNotBlank() } ?: it.name

                FieldMapping(
                    rawName = rawName,
                    constructorName = it.name,
                    getter = { dto -> it.accessor.invoke(dto) }
                )
            }
        } else if (cls.isData) {
            val kotlinConstructor = requireNotNull(cls.primaryConstructor) {
                "Model should have primary constructor"
            }

            val javaConstructor = kotlinConstructor.javaConstructor
                ?: error("Cannot access Java constructor")

            val properties = cls.memberProperties.associateBy { it.name }

            constructor = { args -> javaConstructor.newInstance(*args) }
            params = kotlinConstructor.parameters.map { param ->
                val name = requireNotNull(param.name) {
                    "Cannot get parameter name"
                }
                val rawName = param.findAnnotation<Name>()?.name?.takeIf { it.isNotBlank() } ?: name

                val property = requireNotNull(properties[name]) {
                    "Parameter $name should be accessible"
                }

                FieldMapping(
                    rawName = rawName,
                    constructorName = name,
                    getter = { dto -> property.getter.invoke(dto) }
                )
            }
        } else {
            error("Unsupported type of model declaration")
        }

        return DtoMapping(
            constructor = { mappings -> constructor(params.map { mappings[it] }.toTypedArray()) },
            params = params
        )
    }
}