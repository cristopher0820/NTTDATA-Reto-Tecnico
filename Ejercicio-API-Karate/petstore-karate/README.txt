AUTOMATIZACIÓN DE API DE PETSTORE – KARATE

1. Requisitos previos
- Java 17 (Temurin / AdoptOpenJDK)
- Maven 3.8 o superior
- Visual Studio Code

Verificar versiones:
java -version
mvn -version

2. Configuración del proyecto
Clonar repositorio:
git clone <repository-url>
cd petstore-karate

Instalar dependencias:
mvn clean install -DskipTests

3. Ejecutar pruebas
Ejecutar todas las pruebas de API:
mvn test

4. Informes
Tras la ejecución, Karate genera informes HTML en:
target/karate-reports/karate-summary.html

5. API en prueba
https://petstore.swagger.io/v2

Escenarios cubiertos:
- Añadir mascota
- Obtener mascota por ID
- Actualizar estado de mascota
- Buscar mascota por estado