plugins {
    java
    application
    kotlin("jvm") version "2.5.0"
}

application {
    // NOTE: In case you choose a different main class, make sure to update this path
    mainClass = "hiring.wordcount.KotlinApplicationKt"
    // mainClass = "JavaApplication"
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = application.mainClass
    }

    from(configurations.runtimeClasspath.get().filter { it.name.endsWith("jar") }.map { zipTree(it) })
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.5.0")
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
    failOnNoDiscoveredTests = false
    testLogging {
        events("passed", "skipped", "failed")
    }
}
