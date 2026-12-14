plugins {
    id("java")
    id("io.quarkus")  version "3.40.1.1"
    id("io.freefair.lombok") version "9.8.3"
}

group = "ec.edu.uce.programaciondistribuida"
version = "unspecified"

repositories {
    mavenCentral()
}

val quarkusVersion = "3.40.1.1"

dependencies {
    implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:$quarkusVersion"))

    // Quarkus CDI/CD
    implementation("io.quarkus:quarkus-arc")

    // Quarkus Hibernate JP
    implementation("io.quarkus:quarkus-hibernate-orm:${quarkusVersion}")
    implementation("io.quarkus:quarkus-hibernate-orm-panache:${quarkusVersion}")
    implementation("io.quarkus:quarkus-jdbc-postgresql:${quarkusVersion}")

    //  Quarkus REST
    implementation("io.quarkus:quarkus-rest")

    // Quarkus REST Client JSON-B
    implementation("io.quarkus:quarkus-rest-client-jsonb:${quarkusVersion}")
    implementation("io.quarkus:quarkus-rest-jsonb")

    //Control de cambios DB
    implementation("io.quarkus:quarkus-flyway")
    runtimeOnly("org.flywaydb:flyway-database-postgresql")

    //Service discovery
    implementation("io.smallrye.reactive:smallrye-mutiny-vertx-consul-client")
    implementation("io.quarkus:quarkus-smallrye-health")

    //Load balancer
    implementation("io.quarkus:quarkus-smallrye-stork")
    //implementation("io.smallrye.stork:stork-service-discovery-static-list")
    implementation("io.smallrye.stork:stork-service-discovery-consul")
    implementation("io.quarkus:quarkus-jackson")

}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.compilerArgs.add("-parameters")
}