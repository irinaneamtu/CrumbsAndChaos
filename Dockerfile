# Build stage: compile the app with Maven.
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B package -DskipTests

# Run stage: a small Java 21 runtime with just the app.
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 1001 crumbs
COPY --from=build /app/target/crumbs-and-chaos.jar app.jar
USER crumbs
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:TieredStopAtLevel=1"
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
