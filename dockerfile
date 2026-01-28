# ================================
# Stage 1: build
# ================================
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Cache de dependências
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline

# Build da aplicação
COPY src ./src
RUN mvn -q -DskipTests clean package

# ================================
# Stage 2: runtime (leve e seguro)
# ================================
FROM eclipse-temurin:21-jre-alpine

# Labels básicos (boas práticas)
LABEL org.opencontainers.image.title="dockerized-record" \
      org.opencontainers.image.version="1.0.0" \
      org.opencontainers.image.source="local"

# Cria usuário não-root
RUN addgroup -S app && adduser -S app -G app

WORKDIR /app

# Copia o JAR (usando wildcard para evitar acoplamento à versão)
COPY --from=build /app/target/*jar app.jar

# Permissões
RUN chown -R app:app /app
USER app

# Opções padrão de JVM para containers
# ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:+UseContainerSupport"

# Execução
ENTRYPOINT ["java","-XX:MaxRAMPercentage=75","-XX:+UseContainerSupport","-jar","/app/app.jar"]
