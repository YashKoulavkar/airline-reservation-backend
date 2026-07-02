FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
# Dynamic wildcard so it doesn't break if the version changes slightly
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]