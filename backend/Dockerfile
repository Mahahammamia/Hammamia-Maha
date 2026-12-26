# Image d'execution legere : Alpine + Java 17 (JRE suffit pour lancer un .jar)
FROM alpine/java:17-jre
WORKDIR /app
# Utilisateur non-root (bonne pratique de securite)
RUN addgroup -S app && adduser -S app -G app
COPY target/*.jar app.jar
USER app
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
