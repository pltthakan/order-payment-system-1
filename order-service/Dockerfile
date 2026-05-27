FROM maven:3.9.9-eclipse-temurin-17 AS build

ARG MODULE_NAME
WORKDIR /workspace

COPY pom.xml ./
COPY eureka-server/pom.xml eureka-server/pom.xml
COPY api-gateway/pom.xml api-gateway/pom.xml
COPY user-service/pom.xml user-service/pom.xml
COPY product-service/pom.xml product-service/pom.xml
COPY order-service/pom.xml order-service/pom.xml
COPY inventory-service/pom.xml inventory-service/pom.xml
COPY payment-service/pom.xml payment-service/pom.xml
COPY notification-service/pom.xml notification-service/pom.xml

RUN mvn -q -pl ${MODULE_NAME} -am dependency:go-offline -DskipTests

COPY . .
RUN mvn -q -pl ${MODULE_NAME} -am package -DskipTests

FROM eclipse-temurin:17-jre-jammy

ARG MODULE_NAME
ENV APP_HOME=/app
ENV SPRING_PROFILES_ACTIVE=docker

WORKDIR ${APP_HOME}
COPY --from=build /workspace/${MODULE_NAME}/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
