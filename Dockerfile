FROM alpine/java:17-jre
WORKDIR /app
COPY target/Hammamia-Maha-1.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-cp", "app.jar", "tn.esprit.App"]
