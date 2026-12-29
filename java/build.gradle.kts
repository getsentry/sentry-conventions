plugins {
  `java-library`
  `maven-publish`
  distribution
}

group = "io.sentry"

repositories {
  mavenCentral()
}

dependencies {
  compileOnly("org.jetbrains:annotations:23.0.0")
}

java {
  withJavadocJar()
  withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
  options.release = 11
  options.compilerArgs.addAll(listOf("-Xlint:all", "-Werror"))
}

publishing {
  publications {
    create<MavenPublication>("maven") {
      from(components["java"])
      pom {
        name = "Sentry Conventions (internal)"
        description = "Attribute names from the Sentry Semantic Conventions, for use inside the Sentry Java SDK"
        url = "https://github.com/getsentry/sentry-conventions"
        licenses {
          license {
            name = "MIT"
            url = "https://github.com/getsentry/sentry-conventions/blob/main/LICENSE"
          }
        }
        developers {
          developer {
            id = "getsentry"
            name = "Sentry Team and Contributors"
            url = "https://github.com/getsentry/"
          }
        }
        scm {
          url = "https://github.com/getsentry/sentry-conventions"
          connection = "scm:git:git://github.com/getsentry/sentry-conventions.git"
          developerConnection = "scm:git:ssh://git@github.com/getsentry/sentry-conventions.git"
        }
      }
    }
  }
}

distributions {
  main {
    contents {
      from(tasks.jar, tasks.named("sourcesJar"), tasks.named("javadocJar"))
      from(tasks.named("generatePomFileForMavenPublication"))
      from(tasks.named("generateMetadataFileForMavenPublication"))
    }
  }
}

tasks.distTar { enabled = false }
