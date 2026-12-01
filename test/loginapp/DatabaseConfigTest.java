package loginapp;

import static org.junit.Assert.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class DatabaseConfigTest {

    private static final Path HOME = Paths.get(System.getProperty("java.io.tmpdir"), "loginapp-test-home");

    @BeforeClass
    public static void carpetaPersonalTemporal() throws IOException {
        // Debe ejecutarse antes de que se cargue DatabaseConfig.
        Files.createDirectories(HOME);
        System.setProperty("user.home", HOME.toString());
    }

    @Before
    public void borrarConfiguracion() throws IOException {
        Files.deleteIfExists(HOME.resolve(".loginapp-db.properties"));
    }

    @Test
    public void sinFicheroDevuelveValoresPredeterminados() {
        assertEquals("localhost", DatabaseConfig.get("host"));
        assertEquals("3306", DatabaseConfig.get("port"));
        assertEquals("", DatabaseConfig.get("user"));
    }

    @Test
    public void guardarYLeerConfiguracion() throws IOException {
        DatabaseConfig.save("db.example.com", "3307", "app", "admin", "secreto", "usuarios", "nombre", "clave");
        assertEquals("db.example.com", DatabaseConfig.get("host"));
        assertEquals("3307", DatabaseConfig.get("port"));
        assertEquals("app", DatabaseConfig.get("database"));
        assertEquals("admin", DatabaseConfig.get("user"));
        assertEquals("secreto", DatabaseConfig.get("password"));
        assertEquals("usuarios", DatabaseConfig.get("table"));
        assertEquals("nombre", DatabaseConfig.get("usernameColumn"));
        assertEquals("clave", DatabaseConfig.get("passwordColumn"));
    }

    @Test
    public void guardarRecortaEspaciosPeroNoLaPassword() throws IOException {
        DatabaseConfig.save("  host ", "3306", "bd", " u ", " pw ", "t", "c1", "c2");
        assertEquals("host", DatabaseConfig.get("host"));
        assertEquals("u", DatabaseConfig.get("user"));
        assertEquals(" pw ", DatabaseConfig.get("password"));
    }
}
