FROM maven:3.9.6-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src src
RUN mvn package -DskipTests
RUN rm -f target/*-plain.jar || true

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
# Binding to Render's dynamic PORT
CMD ["sh", "-c", "java -jar app.jar --server.port=${PORT:=8080}"]
