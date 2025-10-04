# ---- build stage ----
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# parallel build and skip tests so first build is faster; remove -DskipTests if you want tests
RUN mvn -B -DskipTests package

# ---- runtime stage ----
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
ARG JAR_FILE=target/*.jar
COPY --from=build /app/${JAR_FILE} ./app.jar

# expose the default Render port (optional)
EXPOSE 10000

# Run and tell Spring Boot to use the PORT env var if present
ENTRYPOINT ["sh", "-c", "java -Djava.security.egd=file:/dev/./urandom -jar /app/app.jar --server.port=${PORT:-10000}"]
