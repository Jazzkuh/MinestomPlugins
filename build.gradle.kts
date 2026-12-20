plugins {
    `java-library`
    `maven-publish`
}

if (group.toString().isBlank()) group = "com.github.Jazzkuh"
if (version == Project.DEFAULT_VERSION) version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    // JitPack rewrites every Maven Central URL to a Google mirror that lags behind on fresh Minestom
    // releases, so pull Minestom through PaperMC's Central proxy (a different host JitPack leaves alone)
    maven("https://repo.papermc.io/repository/maven-public/") {
        content { includeGroup("net.minestom") }
    }
    maven("https://jitpack.io")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
    withSourcesJar()
}

val lombokVersion = "1.18.48"

dependencies {
    compileOnly("org.projectlombok:lombok:$lombokVersion")
    annotationProcessor("org.projectlombok:lombok:$lombokVersion")

    compileOnly("net.minestom:minestom:2026.12.17a-26.4.1")
    compileOnly("com.google.code.gson:gson:2.15.0")

    api("org.jetbrains.kotlin:kotlin-stdlib:2.5.0")
    api("com.github.Minestom:DependencyGetter:v1.0.1") {
        exclude(group = "org.jboss.shrinkwrap.resolver", module = "shrinkwrap-resolver-depchain")
    }
    api("org.jboss.shrinkwrap.resolver:shrinkwrap-resolver-impl-maven:3.3.7")
    api("org.slf4j:slf4j-api:2.0.20")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(25)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
