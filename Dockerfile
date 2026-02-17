# ---------- Stage 1: Build the application ----------
FROM gradle:8.14-jdk21 AS build

WORKDIR /app

COPY . .

RUN gradle clean build -x test


# ---------- Stage 2: Run the application ----------
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]