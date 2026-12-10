plugins {
    kotlin("jvm") version "2.2.10"
    application
}

repositories { mavenCentral() }

kotlin { jvmToolchain(21) }

// El código vive en taller-kotlin/, una carpeta por actividad (estructura pedida en el enunciado)
sourceSets {
    main {
        kotlin.srcDirs(
            "taller-kotlin/actividad1_basicos",
            "taller-kotlin/actividad2_condicionales_null",
            "taller-kotlin/actividad3_poo",
            "taller-kotlin/actividad4_lambdas"
        )
    }
}

// ./gradlew run -Pactividad=actividad1.A1_basicosKt
application {
    mainClass.set((findProperty("actividad") as String?) ?: "actividad1.A1_basicosKt")
    applicationDefaultJvmArgs = listOf("-Dstdout.encoding=UTF-8")
}
