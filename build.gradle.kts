plugins {
    val kotlinVersion = "1.8.10"
    kotlin("jvm") version kotlinVersion
    kotlin("plugin.serialization") version kotlinVersion

    id("net.mamoe.mirai-console") version "2.16.0"
}

group = "com.plugin"
version = "0.1.0"

dependencies{
    implementation ("junit:junit:4.13.2")
    implementation ("org.apache.logging.log4j:log4j-core:2.23.1")
    implementation ("org.apache.logging.log4j:log4j-api:2.23.1")
    implementation("top.mrxiaom.mirai:overflow-core-all:1.0.0")

    //启用lombok
    implementation ("org.projectlombok:lombok:1.18.36")
    annotationProcessor("org.projectlombok:lombok:1.18.36")
    compileOnly("org.projectlombok:lombok:1.18.36")
}

repositories {
    maven("https://maven.aliyun.com/repository/public")
    maven("https://s01.oss.sonatype.org/content/repositories/snapshots")
    mavenCentral()
}

mirai {
    noTestCore = true
    setupConsoleTestRuntime {
        // 移除 mirai-core 依赖
        classpath = classpath.filter {
            !it.nameWithoutExtension.startsWith("mirai-core-jvm")
        }
    }
    jvmTarget = JavaVersion.VERSION_17
}