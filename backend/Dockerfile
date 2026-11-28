
# --------------------------------------------------
# VESTIS EXPRESS - Dockerfile
# Deploy do backend Spring Boot no Render
# Java 21
# --------------------------------------------------

# Imagem com JDK para compilar o projeto
FROM maven:3.9.9-eclipse-temurin-21 AS build

# Diretório de trabalho
WORKDIR /app

# Copia os arquivos do backend para o container
COPY . .

# Compila o projeto e gera o JAR
RUN mvn clean package -DskipTests

# --------------------------------------------------
# Runtime - imagem menor para executar o Spring Boot
# --------------------------------------------------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copia o JAR gerado na etapa de compilação
COPY --from=build /app/target/*.jar app.jar

# Porta padrão, utilizada pelo Render
ENV PORT=10000

# Informa que a aplicação utilizará a porta 10000
EXPOSE 10000

# Inicia o Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]
