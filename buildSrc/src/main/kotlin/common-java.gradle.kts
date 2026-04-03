import org.gradle.accessors.dm.LibrariesForLibs

plugins {
  id("java-library")
  id("xyz.jpenilla.run-paper")
  id("xyz.jpenilla.resource-factory-paper-convention")
}

val projectExtension: ProjectExtension = extensions.create("example", ProjectExtension::class.java)
val libs = the<LibrariesForLibs>()

repositories {
  mavenCentral()
  maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
  compileOnly(libs.paper.api)
}

java {
  toolchain.languageVersion = JavaLanguageVersion.of(21)
}

paperPluginYaml {
  apiVersion = libs.versions.minecraft
  author = projectExtension.author
  contributors = projectExtension.contributors
  description = projectExtension.description
}

afterEvaluate {
  if (projectExtension.description.isPresent) {
    description = projectExtension.description.get()
  }

  paperPluginYaml {
    main = "${project.group}.${projectExtension.id.get().lowercase()}.${projectExtension.id.get()}Example"
    if (projectExtension.bootstrap.orElse(false).get()) {
      bootstrapper = main.get() + "Bootstrap"
    }
  }
}

tasks {
  runServer {
    minecraftVersion(libs.versions.minecraft.get())
    jvmArgs("-Xmx2G", "-Xms2G", "-Dcom.mojang.eula.agree=true")
  }

  compileJava {
    options.release = 21
    options.compilerArgs.add("-Xlint:deprecation")
  }
}

abstract class ProjectExtension @Inject constructor(objects: ObjectFactory) {
  val id: Property<String> = objects.property(String::class.java)
  val description: Property<String> = objects.property(String::class.java)
  val author: Property<String> = objects.property(String::class.java)
  val contributors: ListProperty<String> = objects.listProperty(String::class.java)
  val bootstrap: Property<Boolean> = objects.property(Boolean::class.java)
}
