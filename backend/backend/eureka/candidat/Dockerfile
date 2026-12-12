FROM eclipse-temurin:17-jre
WORKDIR /app
EXPOSE 8081
COPY target/candidat-*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
