package loginapp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * Lee y guarda la configuración de acceso a la base de datos en el fichero
 * .loginapp-db.properties de la carpeta personal del usuario.
 *
 * Si el fichero no existe se usan los valores predeterminados (host, puerto,
 * base de datos, tabla y columnas); el usuario y la contraseña de MySQL se
 * dejan vacíos y se rellenan desde la ventana de configuración.
 *
 * @author Nekane Otero Hernández
 * @version 1.0
 */
public class DatabaseConfig {

    private static final Path FILE = Paths.get(System.getProperty("user.home"), ".loginapp-db.properties");
    private static final Properties defaults = new Properties();

    static {
        defaults.setProperty("host", "localhost");
        defaults.setProperty("port", "3306");
        defaults.setProperty("database", "employees");
        defaults.setProperty("user", "");
        defaults.setProperty("password", "");
        defaults.setProperty("table", "employees");
        defaults.setProperty("usernameColumn", "first_name");
        defaults.setProperty("passwordColumn", "last_name");
    }

    /**
     * Carga la configuración (valores guardados sobre los predeterminados).
     *
     * @return propiedades de conexión
     */
    public static Properties load() {
        Properties p = new Properties(defaults);
        if (Files.exists(FILE)) {
            try (InputStream in = Files.newInputStream(FILE)) {
                p.load(in);
            } catch (IOException e) {
                System.err.println("No se pudo leer la configuración: " + e.getMessage());
            }
        }
        return p;
    }

    /**
     * Guarda la configuración en el fichero del usuario.
     *
     * @param host            servidor MySQL
     * @param port            puerto
     * @param database        nombre de la base de datos
     * @param user            usuario de MySQL
     * @param password        contraseña de MySQL
     * @param table           tabla de usuarios
     * @param usernameColumn  columna con el nombre de usuario
     * @param passwordColumn  columna con la contraseña
     * @throws IOException si no se puede escribir el fichero
     */
    public static void save(String host, String port, String database, String user, String password, String table,
            String usernameColumn, String passwordColumn) throws IOException {
        Properties p = new Properties();
        p.setProperty("host", host.trim());
        p.setProperty("port", port.trim());
        p.setProperty("database", database.trim());
        p.setProperty("user", user.trim());
        p.setProperty("password", password);
        p.setProperty("table", table.trim());
        p.setProperty("usernameColumn", usernameColumn.trim());
        p.setProperty("passwordColumn", passwordColumn.trim());
        try (OutputStream out = Files.newOutputStream(FILE)) {
            p.store(out, "Configuración local de la base de datos");
        }
    }

    /**
     * Devuelve un parámetro de configuración.
     *
     * @param key nombre del parámetro (host, port, database, user, password, table, usernameColumn, passwordColumn)
     * @return su valor
     */
    public static String get(String key) {
        return load().getProperty(key, defaults.getProperty(key));
    }
}
