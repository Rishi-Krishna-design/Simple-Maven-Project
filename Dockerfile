FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY target/prime-number-ci-1.0-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
