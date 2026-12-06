plugins {
    alias(libs.plugins.velocityPlugin)
}

velocityPlugin {
    velocity(libs.velocity.api)
    jarName = "WarnActions-${project.version}"
}

repositories {
    mavenCentral()
    listOf("https://mvn-repo.arim.space/lesser-gpl3", "https://mvn-repo.arim.space/affero-gpl3").forEach {
        maven {
            url = uri(it)
            mavenContent {
                includeGroupAndSubgroups("space.arim")
            }
        }
    }
}

dependencies {
    compileOnly(libs.libertybans)

    implementation(libs.codec4j.io.yaml) {
        exclude("org.yaml", "snakeyaml")
    }
}

tasks.shadowJar {
    minimize()
    relocate("dev.siroshun.codec4j", "${project.group}.libs.codec4j")
    relocate("dev.siroshun.jfun", "${project.group}.libs.jfun")
}
