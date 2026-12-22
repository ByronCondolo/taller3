plugins {
    id("java")
}

group = "org.example"
version = "unspecified"

repositories {
    mavenCentral()
}
var langchain4jVersion = "1.23.0"

dependencies {

    implementation("dev.langchain4j:langchain4j:${langchain4jVersion}")
    implementation("dev.langchain4j:langchain4j-embeddings:${langchain4jVersion}-beta33")
    implementation("dev.langchain4j:langchain4j-open-ai:${langchain4jVersion}")
    implementation("ch.qos.logback:logback-classic:1.6.6")

}

