FROM eclipse-temurin:17-jdk
ARG JAR_FILE=target/docker-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app_dockerspring.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app_dockerspring.jar"]

