FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/quarkus-app/ /app/

EXPOSE 8080

CMD ["java", "-jar", "/app/quarkus-run.jar"]