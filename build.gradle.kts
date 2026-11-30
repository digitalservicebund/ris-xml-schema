import org.gradle.api.publish.maven.MavenPublication

plugins {
    base
    `java-library`
    `maven-publish`
}

group = "de.bund.digitalservice"
version = System.getenv("RELEASE_VERSION") ?: "0.0.1-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

dependencies {}

tasks.named<Jar>("jar") {
    description = "Copies the schema files into the jar."
    group = "build"

    from("schema") {
        include("**/*.xsd", "**/*.sch", "**/*.xsl")
        into("schema")
    }
}

repositories {
    mavenCentral()
    gradlePluginPortal()
    maven {
        setUrl("https://plugins.gradle.org/m2/")
    }
}

publishing {
  repositories {
    maven {
      name = "GitHubPackages"
      url = uri("https://maven.pkg.github.com/digitalservicebund/ris-xml-schema")
      credentials {
        username = System.getenv("GITHUB_ACTOR")
        password = System.getenv("GITHUB_TOKEN")
      }
    }
  }
  publications {
    create<MavenPublication>("gpr") {
      from(components["java"])
    }
  }
}
