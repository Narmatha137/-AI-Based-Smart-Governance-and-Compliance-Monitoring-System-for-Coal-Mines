FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn -s settings.xml -q -DskipTests package
FROM eclipse-temurin:17-jre
COPY --from=build /app/target/coal-governance-1.0.0.jar app.jar
ENTRYPOINT java -Dserver.port=${PORT:-8080} -jar app.jar
