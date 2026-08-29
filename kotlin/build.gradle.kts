plugins {
    kotlin("jvm") version "2.2.20"
    id("com.diffplug.spotless") version "7.0.2"
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)

    sourceSets {
        main {
            kotlin.srcDirs("solution/src")
        }
        test {
            kotlin.srcDirs("solution/test")
        }
    }
}

dependencies {
    implementation(platform("org.jetbrains.kotlin:kotlin-bom"))
    implementation("org.jetbrains.kotlin:kotlin-reflect")

    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation("io.mockk:mockk:1.13.5")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.12.2")
}

configure<com.diffplug.gradle.spotless.SpotlessExtension> {
    kotlin {
        ktlint().editorConfigOverride(
            mapOf(
                "insert_final_newline" to "true",
            ),
        )
    }
    kotlinGradle {
        ktlint()
    }
}

tasks.check {
    dependsOn("spotlessCheck")
}

tasks.test {
    useJUnitPlatform()
    include("**/*Test.class*", "**/*Should.class*")
    testLogging { events("passed", "skipped", "failed") }
}
