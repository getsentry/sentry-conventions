plugins {
  `java-library`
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
}

tasks.withType<JavaCompile>().configureEach {
  options.encoding = "UTF-8"
  options.release = 11
  options.compilerArgs.addAll(listOf("-Xlint:all", "-Werror"))
}

tasks.withType<Javadoc>().configureEach {
  options.encoding = "UTF-8"
}
