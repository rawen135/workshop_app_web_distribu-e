FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/candidature-*.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app.jar"]
