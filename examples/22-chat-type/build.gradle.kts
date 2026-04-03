plugins {
  id("common-java")
}

example {
  id = "ChatType"
  description = "Examples for custom chat types."
  author = "Strokkur24"
  bootstrap = true
}

sourceSets {
  create("datapack") {
    resources.srcDir(projectDir.resolve("src/main/datapack"))
  }
}

tasks.withType(Jar::class.java) {
  from(sourceSets["datapack"].resources) {
    into("datapack")
  }
}
