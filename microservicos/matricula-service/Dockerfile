# =============================================================
# Dockerfile — matricula-service (porta 8081)
# Build em dois estagios: compila com Maven e roda com JRE leve
# =============================================================

# Estagio 1: compilacao
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
# Baixa dependencias antes de copiar o codigo (cache de camadas Docker)
RUN mvn dependency:go-offline -q
COPY src ./src
RUN mvn clean package -DskipTests -q

# Estagio 2: execucao (imagem minima — sem Maven, sem JDK)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
