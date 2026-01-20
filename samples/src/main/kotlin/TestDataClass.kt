package funn.j2k.samples

import funn.j2k.jakamap.annotations.Name

data class TestDataClass(val foo: Int, @Name("foobar") val bar: String)
