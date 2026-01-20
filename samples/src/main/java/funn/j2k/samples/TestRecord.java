package funn.j2k.samples;

import funn.j2k.jakamap.annotations.Name;

public record TestRecord(int foo, @Name(name="foobar") String bar) {
}
