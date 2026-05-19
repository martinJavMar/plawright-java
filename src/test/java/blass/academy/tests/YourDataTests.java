package blass.academy.tests;

import blass.academy.models.InfoUsuario;
import blass.academy.utils.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class YourDataTests extends BaseTest {
    @BeforeEach
    void setUp() {
        loginPage.autenticarse();
        yourDataPage.navigate();
    }

    @Test
    void navegacionProductosTest() {
        yourDataPage.clickBtnCancelar();
    }

    @Test
    void navegacionCheckOutTest() {
        final var infoUsuario= new InfoUsuario("Blass","Academy","blass@academy.com");
        yourDataPage.rellenarFormulario(infoUsuario);
    }

    @Test
    void correoErronesTest() {
        final var infoUsuario=new InfoUsuario("Blass","Academy","blass.academy.com");
        yourDataPage.rellenarFormulario(infoUsuario);
        assertThat(yourDataPage.getMensajeError()).hasText("El correo ingresado es incorrecto");
    }

}
