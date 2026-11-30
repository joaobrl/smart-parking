FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY target/subscription-service-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
