plugins {
    kotlin("jvm") version "1.9.23"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // OkHttp: para hacer la conexión a la API
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    // Gson: para convertir el JSON en objetos de Kotlin
    implementation("com.google.code.gson:gson:2.10.1")
}

application {
    // Clase donde está la función main()
    mainClass.set("MainKt")
}

kotlin {
    jvmToolchain(17)
}
