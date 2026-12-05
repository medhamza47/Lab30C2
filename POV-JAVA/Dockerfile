FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY target/point-of-sale-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8282
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
