# Usa una imagen base oficial de Java 17
FROM eclipse-temurin:17-jdk-jammy

# Define un directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia los archivos necesarios del wrapper de Maven
COPY .mvn/ .mvn
COPY mvnw pom.xml ./

# Opcional: descarga las dependencias primero para acelerar builds futuros
# RUN ./mvnw dependency:go-offline

# Copia el código fuente de tu aplicación
COPY src ./src

# Compila la aplicación y crea el .jar
# -DskipTests omite la ejecución de tests durante el build
RUN ./mvnw package -DskipTests

# Expone el puerto en el que corre Spring Boot
EXPOSE 8080

# El comando para ejecutar la aplicación cuando se inicie el contenedor
# Asegúrate de que el nombre del .jar coincida con tu 'artifactId' en pom.xml
CMD ["java", "-jar", "target/personal-finance-api-0.0.1-SNAPSHOT.jar"]