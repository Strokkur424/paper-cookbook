plugins {
  id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "paper-cookbook"

rootDir.resolve("examples").listFiles().forEach {
  include(it.name)
  project(":${it.name}").projectDir = it
}
