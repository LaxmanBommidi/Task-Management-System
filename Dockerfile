
# Use Java Runtime from Open JDK image
FROM openjdk:29-ea-oracle

WORKDIR /TaskManagementApplication

COPY /target/*.jar TaskManagement-app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "TaskManagement-app.jar"]
