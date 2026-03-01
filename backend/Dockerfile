FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -e -B dependency:go-offline
COPY src ./src
RUN mvn -q -e -B clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S kasa && adduser -S kasauye -G kasa
COPY --from=build /app/target/kasavault-1.0.0.jar app.jar
EXPOSE 8080
USER kasauye
ENTRYPOINT ["java","-jar","/app/app.jar"]
