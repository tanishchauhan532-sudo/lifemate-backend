# Stage 1: Build the engine
FROM eclipse-temurin:24-jdk AS build
WORKDIR /app
COPY src/main/java/com/lifemate/backend .
RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

# Stage 2: Run the engine
FROM eclipse-temurin:24-jre
EXPOSE 8080
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]