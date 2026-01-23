plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.maven.publish)
}

dependencies {
    implementation(libs.kotlin.reflect)
}

group = "fun.j2k"
version = "0.1.1"

mavenPublishing {
    publishToMavenCentral()

    signAllPublications()

    coordinates(group.toString(), "jakamap", version.toString())

    pom {
        name = "JakaMap"
        description = "Library for declaring simple and convenient mappings"
        inceptionYear = "2026"

        url = "https://github.com/jaka2005/jakamap/"

        licenses {
            license {
                name = "MIT License"
                url = "https://opensource.org/licenses/MIT"
            }
        }
        developers {
            developer {
                id = "jaka2005"
                name = "jaka2005"
                url = "https://github.com/jaka2005/"
            }
        }
        scm {
            url = "https://github.com/jaka2005/jakamap/"
            connection = "scm:git:git://github.com/jaka2005/jakamap.git"
            developerConnection = "scm:git:ssh://git@github.com/jaka2005/jakamap.git"
        }
    }
}
