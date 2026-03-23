plugins {
    java
    id("org.springframework.boot") version "${property("springBootVersion")}"
    id("io.spring.dependency-management") version "${property("springDependencyManagementVersion")}"
}

val javaVersion: String by project
val springCloudVersion: String by project

group = "${property("group")}"
version = "${property("version")}"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(javaVersion))
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Test> {
    useJUnitPlatform()
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.cloud:spring-cloud-dependencies:$springCloudVersion")
    }
}

dependencies {
    implementation("org.springframework.cloud:spring-cloud-starter-netflix-eureka-server")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
