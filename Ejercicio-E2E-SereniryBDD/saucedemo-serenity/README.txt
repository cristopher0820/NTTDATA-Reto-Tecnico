E2E Purchase Flow - Saucedemo with Serenity BDD
==============================================

1. Prerequisitos
----------------
- Sistema operativo: Windows 10/11 o macOS.
- JDK 11 o 17 instalado y configurado en la variable de entorno JAVA_HOME.
- Apache Maven 3.8.6 o superior (accesible desde la línea de comandos).
- Visual Studio Code con el "Extension Pack for Java".
- Google Chrome instalado (el test usa Chrome como navegador por defecto).

Versiones usadas durante el desarrollo:
- JDK 17
- Maven 3.9.x
- Serenity BDD 4.3.4
- JUnit 4.13.2
- Selenium Java 4.18.1


2. Comandos de instalación
--------------------------
Desde la carpeta raíz del proyecto (donde está el pom.xml):

- Descargar dependencias del proyecto:
    mvn clean compile

- (Opcional) Descargar dependencias sin ejecutar tests:
    mvn clean install -DskipTests


3. Instrucciones para ejecutar los tests
----------------------------------------
1. Abrir el proyecto en Visual Studio Code.
2. Verificar que JAVA_HOME y MAVEN estén configurados correctamente:
    java -version
    mvn -v
3. Ejecutar los tests desde la terminal del proyecto:
    mvn clean verify
4. Al finalizar la ejecución, abrir el reporte de Serenity en:
    target/site/serenity/index.html
5. El flujo automatizado realiza:
    - Login en https://www.saucedemo.com con:
        usuario: standard_user
        password: secret_sauce
    - Agrega dos productos al carrito.
    - Visualiza el carrito.
    - Completa el formulario de compra.
    - Finaliza la compra y valida el mensaje:
        "THANK YOU FOR YOUR ORDER".


4. Información adicional
------------------------
- El archivo de configuración de Serenity se encuentra en:
    serenity.properties
  donde se define el navegador (Chrome) y la URL base del sistema bajo prueba.
- Los Page Objects utilizados se encuentran en:
    src/test/java/com/exercise/saucedemo/pages
- Las clases de pasos (Steps) se encuentran en:
    src/test/java/com/exercise/saucedemo/steps
- La suite de pruebas (test runner) se encuentra en:
    src/test/java/com/exercise/saucedemo/tests/CompletePurchaseTest.java