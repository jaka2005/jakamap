package funn.j2k.jakamap.annotations

import java.lang.annotation.ElementType

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.VALUE_PARAMETER)
@java.lang.annotation.Target(ElementType.RECORD_COMPONENT)
annotation class Name(val name: String)
