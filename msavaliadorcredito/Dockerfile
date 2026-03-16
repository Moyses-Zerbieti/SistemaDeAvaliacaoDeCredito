#build
FROM maven:3.9.12-eclipse-temurin-17 as build

WORKDIR /build

COPY . .

RUN mvn clean package -DskipTests

#run
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=build build/target/msavaliadorcredito.jar app.jar

ENTRYPOINT java -jar app.jar