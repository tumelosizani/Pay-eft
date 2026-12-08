val modules = listOf(
    "common-events",
    "customer-service",
    "gateway-service",
    "consent-service",
    "transaction-service",
    "twofa-service",
)

tasks.register("test") {
    group = "verification"
    description = "Runs tests across all modules."
    dependsOn(modules.map { gradle.includedBuild(it).task(":test") })
}

tasks.register("check") {
    group = "verification"
    description = "Runs check across all modules."
    dependsOn(modules.map { gradle.includedBuild(it).task(":check") })
}

tasks.register("assemble") {
    group = "build"
    description = "Assembles all modules."
    dependsOn(modules.map { gradle.includedBuild(it).task(":assemble") })
}

tasks.register("build") {
    group = "build"
    description = "Builds and tests all modules."
    dependsOn(modules.map { gradle.includedBuild(it).task(":build") })
}

tasks.register("clean") {
    group = "build"
    description = "Cleans all modules."
    dependsOn(modules.map { gradle.includedBuild(it).task(":clean") })
}
