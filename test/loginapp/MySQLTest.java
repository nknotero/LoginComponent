package loginapp;

import static org.junit.Assert.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

/** Pruebas sin servidor MySQL: comprueban el comportamiento ante fallo de conexión. */
public class MySQLTest {

    private static final Path HOME = Paths.get(System.getProperty("java.io.tmpdir"), "loginapp-test-home");

    @BeforeClass
    public static void carpetaPersonalTemporal() throws IOException {
        Files.createDirectories(HOME);
        System.setProperty("user.home", HOME.toString());
    }

    @Before
    public void servidorInalcanzable() throws IOException {
        // Puerto 1: no hay ningún servidor escuchando.
        DatabaseConfig.save("localhost", "1", "bd", "root", "", "usuarios", "usuario", "clave");
    }

    @Test
    public void sinServidorNoHayConexion() {
        assertNull(MySQL.getConnection());
    }

    @Test
    public void sinServidorElLoginNoEsValido() {
        assertFalse(MySQL.validarUsuario("ana", "1234"));
    }

    @Test
    public void sinServidorNoSeRegistraUsuario() {
        assertFalse(MySQL.registrarUsuario("ana", "1234"));
    }
}
