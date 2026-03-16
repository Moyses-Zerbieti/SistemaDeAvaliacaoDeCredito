#build
FROM maven:3.9.12-eclipse-temurin-17 as build

WORKDIR /build

COPY . .

RUN mvn clean package -DskipTests

#build
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=build build/target/gateway.jar app.jar

EXPOSE 8080
ENV KEYCLOAK_PORT=8081

ENTRYPOINT java -jar app.jar