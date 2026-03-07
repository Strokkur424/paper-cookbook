plugins {
  id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "paper-cookbook"

rootDir.resolve("examples").listFiles().forEach {
  val name = it.name.substring(3);
  include(name)
  project(":$name").projectDir = it
}
