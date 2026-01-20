package funn.j2k.jakamap

import java.util.concurrent.ConcurrentHashMap
import kotlin.reflect.KClass

internal object MappingCache {
    private val cache = ConcurrentHashMap<KClass<*>, DtoMapping<*>>()

    @Suppress("UNCHECKED_CAST")
    fun <E : Any> getMapping(
        cls: KClass<E>,
        mappingBuilder: (KClass<E>) -> DtoMapping<E>
    ): DtoMapping<E> = cache.getOrPut(cls) {
        mappingBuilder(cls)
    } as DtoMapping<E>
}