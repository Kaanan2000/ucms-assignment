# ---------- Build stage ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Cache deps first
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline

# Build app
COPY src ./src
RUN mvn -q -DskipTests=true clean package

# ---------- Runtime stage ----------
FROM eclipse-temurin:17-jre
WORKDIR /app

# Non-root user for safety
RUN useradd -ms /bin/bash appuser
USER appuser

# Copy the fat jar from the build stage
ARG JAR_FILE=/app/target/*.jar
COPY --from=build ${JAR_FILE} app.jar

# Allow passing JVM flags like memory / GC tuning
ENV JAVA_OPTS=""

EXPOSE 8080
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar app.jar"]
