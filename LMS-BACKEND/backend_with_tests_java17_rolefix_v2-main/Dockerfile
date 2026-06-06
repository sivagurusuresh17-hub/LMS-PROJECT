# Stage 1: build with Maven (uses official Maven image containing mvn)
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom.xml and download dependencies first for caching
COPY pom.xml .
RUN mvn -B -ntp dependency:go-offline

# Copy source and build
COPY src ./src
RUN mvn -B -DskipTests package

# Stage 2: runtime image (slim)
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copy the built jar (matches any jar produced)
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
