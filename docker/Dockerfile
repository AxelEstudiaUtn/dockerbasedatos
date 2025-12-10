# --- ETAPA 1: CONSTRUCCIÓN (Cocinar el pastel) ---
# Usamos una imagen que tiene Maven instalado para compilar
FROM maven:3.8.5-openjdk-17 AS build

# Copiamos el código fuente de tu carpeta al contenedor
COPY . .

# Ejecutamos Maven para crear el archivo .jar (saltando los tests para ir rápido)
RUN mvn clean package -DskipTests

# --- ETAPA 2: EJECUCIÓN (Servir el pastel) ---
# Usamos una imagen ligera solo con Java para ejecutar la app
FROM eclipse-temurin:17-jdk-alpine

# Copiamos el .jar que cocinamos en la etapa anterior (build)
# OJO: Aquí le decimos que lo traiga de la etapa "build"
COPY --from=build /target/docker-0.0.1-SNAPSHOT.jar app_dockerspring.jar

# Exponemos el puerto
EXPOSE 8080

# Arrancamos la aplicación
ENTRYPOINT ["java", "-jar", "app_dockerspring.jar"]
