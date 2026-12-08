plugins {
    id("dev.dini.spring-service")
}

dependencies {
    implementation("dev.dini:common-events")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.cloud:spring-cloud-starter-openfeign")
    implementation("org.springframework.boot:spring-boot-starter-kafka")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.0")
    testImplementation("org.springframework.kafka:spring-kafka-test")
    "developmentOnly"("org.springframework.boot:spring-boot-devtools")
}
