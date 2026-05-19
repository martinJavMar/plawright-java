package blass.academy.tests;

import blass.academy.models.Credencial;
import blass.academy.utils.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

public class LoginTests extends BaseTest {
    @BeforeEach
    void setUp() {
        loginPage.navigate();
    }

    @Test
    void usuarioInexistenteTest() {
        final var credencialInexistente= new Credencial("blass","academy");
        loginPage.rellenarFormulario(credencialInexistente);
        assertThat(loginPage.getMensajeError()).hasText("Usuario y/o clave incorrectas");
    }

    @Test
    void usuarioBloqueadoTest() {
        final var usuarioBloqueado= new Credencial("blocked_user","secret_blass_academy");
        loginPage.rellenarFormulario(usuarioBloqueado);
        assertThat(loginPage.getMensajeError()).hasText("Este usuario ha sido bloqueado");
    }


    @Test
    void uiTest() {
        assertAll(
                () -> assertThat(loginPage.getImgBlass()).isVisible(),
                () -> assertThat(loginPage.getUsernameLis()).hasText(new String[]{"standard_user", "blocked_user",
                        "timeout_user"}),
                () -> assertThat(loginPage.getPassword()).hasText(new String[]{"secret_blass_academy"})


                );
    }

    @Test
    void usuarioRealTest() {
        final var standarUser= new Credencial("standard_user","secret_blass_academy");
        loginPage.rellenarFormulario(standarUser);
    }
}
