# Intentional vulnerability: Outdated Java 8 base image with known vulnerabilities
FROM openjdk:8-jdk

# Intentional vulnerability: Running as root
USER root

WORKDIR /app

# Copy the built jar file
COPY backend/target/securetrade-demo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
