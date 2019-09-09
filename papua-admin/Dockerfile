FROM openjdk:11
ENTRYPOINT ["./gradlew", "build", "-x" , "test"]
ARG DEPENDENCY=build/libs
ADD ${DEPENDENCY}/papua-admin-0.0.1-SNAPSHOT.jar app.jar
ENV SPRING_PROFILES_ACTIVE prod
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]