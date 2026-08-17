FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/app.jar app.jar
EXPOSE 8080
EXPOSE 9090
ENTRYPOINT ["java", "-jar", "app.jar"]