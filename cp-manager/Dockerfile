# Dockerfile — cp-manager
FROM maven:3.9-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY lib/ ./lib/
RUN mvn install:install-file -Dfile=lib/cachalote-agent-0.1.0.jar -DpomFile=lib/cachalote-agent-0.1.0.pom -DgroupId=com.cachalote -DartifactId=cachalote-agent -Dversion=0.1.0 -Dpackaging=jar -DlocalRepositoryPath=/root/.m2/repository -q && mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S a && adduser -S u -G a
COPY --from=build /app/target/*.jar app.jar
HEALTHCHECK --interval=15s --timeout=5s --retries=3 CMD wget -qO- http://localhost:8085/api/health/ping || exit 1
EXPOSE 8085
USER u
ENTRYPOINT ["java", "-jar", "app.jar"]
