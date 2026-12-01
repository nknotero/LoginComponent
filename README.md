# LoginComponent

Componente JavaFX de login de usuarios contra una base de datos MySQL (local o remota).

## Descripción

- **Qué es:** librería (`loginapp.jar`) que muestra una ventana de login, valida usuario y contraseña en una tabla MySQL y ofrece una ventana para configurar la conexión.
- **Para qué sirve:** añadir autenticación a una aplicación JavaFX de escritorio sin programar el login.
- **A quién va dirigido:** desarrolladores Java que construyen aplicaciones JavaFX y disponen de una tabla MySQL con usuario y contraseña.

La configuración (servidor, puerto, base de datos, credenciales MySQL, tabla y columnas) se introduce desde la propia ventana y se guarda en `~/.loginapp-db.properties`. No es necesario modificar el código.

## Dependencias

| Elemento | Versión |
|---|---|
| JDK | 21 o superior |
| JavaFX (`javafx.controls`, `javafx.fxml`) | 21 o superior |
| MySQL Connector/J | 8.x o superior (solo en ejecución) |
| Servidor MySQL | 5.7 o superior |
| JUnit 4 + Hamcrest Core (solo tests) | 4.13.2 + 1.3 |

## Contenido del repositorio

```
dist/loginapp.jar     clases + código fuente + recursos (.fxml, style.css)
src/loginapp/         código fuente
examples/             ejemplo de integración
test/loginapp/        código fuente de los tests
docs/                 Javadoc
```

## Uso

1. Añadir al proyecto `dist/loginapp.jar`, las librerías JavaFX y `mysql-connector-j.jar`.
2. Crear un objeto `Login`, escuchar `Login.isValidated` y llamar a `login()`:

```java
Login.isValidated.addListener((obs, antes, ahora) -> {
    if (ahora) {
        Login.login_stage.close();
        // abrir la aplicación propia
    }
});
new Login().login();
```

3. Ejecutar la aplicación. Ejemplo completo: [`examples/EjemploIntegracion.java`](examples/EjemploIntegracion.java).
4. En la ventana de login, pulsar **Configuración Base de Datos** e indicar los datos de conexión, la tabla y las columnas de usuario y contraseña. Pulsar **Guardar**.

Ejecución del ejemplo (`$FX` = carpeta `lib` de JavaFX):

```
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -cp dist/loginapp.jar -d out examples/EjemploIntegracion.java
java  --module-path $FX --add-modules javafx.controls,javafx.fxml -cp "out:dist/loginapp.jar:mysql-connector-j.jar" EjemploIntegracion
```

(En Windows, usar `;` como separador del classpath.)

### API pública

| Miembro | Descripción |
|---|---|
| `new Login()` | Crea el componente (no abre ventana). |
| `login()` | Muestra la ventana de login. |
| `Login.isValidated` | `BooleanProperty`; pasa a `true` cuando el usuario se valida. |
| `Login.login_stage` | Ventana del componente (para cerrarla tras la validación). |

## Generar el .jar y el Javadoc

```
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -d build src/loginapp/*.java
cp src/loginapp/*.fxml src/loginapp/style.css build/loginapp/
jar --create --file dist/loginapp.jar -C build . -C src .
javadoc --module-path $FX --add-modules javafx.controls,javafx.fxml -sourcepath src -d docs loginapp
```

## Tests

Tests unitarios con JUnit 4 (solo código fuente en `test/`). No requieren servidor MySQL.
Librerías: `junit-4.13.2.jar` y `hamcrest-core-1.3.jar` ([Maven Central](https://repo1.maven.org/maven2/)).

```
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -cp "build:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" -d out-test test/loginapp/*.java
java  --module-path $FX --add-modules javafx.controls,javafx.fxml -cp "out-test:build:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore loginapp.LoginTest loginapp.DatabaseConfigTest loginapp.MySQLTest
```

## Notas

- Las contraseñas se comparan en texto plano con la columna indicada. Usar solo con tablas que almacenen la contraseña de ese modo.
- Los nombres de base de datos, tabla y columnas solo admiten letras, números y `_`.

## Autoría

Nekane Otero Hernández · v1.0
