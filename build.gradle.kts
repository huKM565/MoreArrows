plugins {
    kotlin("jvm") version "2.2.20"
    id("com.gradleup.shadow") version "9.4.1"
    id("xyz.jpenilla.run-paper") version "3.0.2"
    id("ru.hukm.effective-plugin") version "1.0.0-SNAPSHOT"
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
    compileOnly("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
    compileOnly("ru.hukm:EffectiveSpigot:1.0-SNAPSHOT")
    implementation("org.bstats:bstats-bukkit:3.1.0")
}

kotlin {
    jvmToolchain(21)
}
tasks.withType<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar> {
    relocate("kotlin", "ru.hukm.effectiveSpigot.libs.kotlin")
    relocate("org.jetbrains", "ru.hukm.effectiveSpigot.libs.org.jetbrains")
    relocate("org.bstats", "ru.hukm.moreArrows.libs.org.bstats")
}

// 1. Копирование JAR на сервер
val copyJarToServer by tasks.registering(Copy::class) {
    dependsOn(tasks.named("shadowJar"))
    mustRunAfter(tasks.named("shadowJar"))
    doNotTrackState("Папка сервера содержит динамические файлы")
    val destFolder = file("/mnt/sda2/перенос/server/plugins/")
    from(tasks.named<Jar>("shadowJar").get().archiveFile)
    into(destFolder)
    doFirst {
        if (!destFolder.exists()) {
            throw GradleException("Папка сервера не найдена: ${destFolder.absolutePath}")
        }
    }
}

// 2. Копирование исходников
val copySourceToDecomp by tasks.registering(Copy::class) {
    from("src/main/kotlin/ru/hukm")
    into("/home/hukm/pluginLibs")
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
}

tasks {
    build {
        dependsOn(shadowJar)
        dependsOn(copyJarToServer)
        dependsOn(copySourceToDecomp)
    }

    runServer {
        // Configure the Minecraft version for our task.
        // This is the only required configuration besides applying the plugin.
        // Your plugin's jar (or shadowJar if present) will be used automatically.
        minecraftVersion("1.21.11")
        jvmArgs("-Xms2G", "-Xmx2G")
    }

    processResources {
        val props = mapOf("version" to version)
        filesMatching("plugin.yml") {
            expand(props)
        }
    }
}
