subprojects {
    apply(plugin = "java")

    group = "com.javaproj1"
    version = "1.0-SNAPSHOT"

    configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }

    repositories {
        mavenCentral()
    }
}
