# Étape 1 : compiler le projet avec Maven et Java 8
FROM maven:3.9-eclipse-temurin-8 AS build
WORKDIR /app
# Le pom.xml d'abord : les dépendances restent en cache tant qu'il ne change pas
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B package

# Étape 2 : image finale, avec seulement Java et le .jar
FROM eclipse-temurin:8-jre
WORKDIR /app
RUN useradd --system hello
USER hello
COPY --from=build /app/target/hello-back-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
