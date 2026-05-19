package blass.academy.tests;

import blass.academy.pages.CheckOutPage;
import blass.academy.utils.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

public class CheckOutTests extends BaseTest {
    @BeforeEach
    void setUp() {
        loginPage.autenticarse();
        checkOutPage.navigate();

    }

    @Test
    void volverIniociTest() {
        assertThat(titleBar.getTitulo()).hasText("Compra Completada");
        checkOutPage.haciendoClickBtnInicio();
        assertThat(titleBar.getTitulo()).hasText("Productos");
    }

    @Test
    void validandoHeadingTest() {
        assertAll(
                ()->assertThat(checkOutPage.getTextoHeading()).hasText("Gracias por su pedido!"),
                ()->assertThat(checkOutPage.getTextoSubHeading()).hasText("Su pedido ha sido enviado y llegará tan rápido como pueda llegar.")
        );
    }
}
