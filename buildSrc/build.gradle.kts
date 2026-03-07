plugins {
  `kotlin-dsl`
}

repositories {
  gradlePluginPortal();
}

dependencies {
  implementation(libs.plugin.resource.factory.paper)
  implementation(libs.plugin.run.paper)

  // for version catalog inside convention plugin
  implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))
}

kotlin {
  jvmToolchain(21)
}
