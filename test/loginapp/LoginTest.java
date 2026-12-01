package loginapp;

import static org.junit.Assert.*;

import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.After;
import org.junit.Test;

public class LoginTest {

    @After
    public void restablecer() {
        Login.isValidated.set(false);
    }

    @Test
    public void noValidadoPorDefecto() {
        assertFalse(Login.isValidated.get());
    }

    @Test
    public void cambioDeEstadoSeNotificaAlListener() {
        AtomicBoolean notificado = new AtomicBoolean(false);
        Login.isValidated.addListener((obs, antes, ahora) -> notificado.set(ahora));
        Login.isValidated.set(true);
        assertTrue(notificado.get());
    }
}
