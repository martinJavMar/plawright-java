package blass.academy.tests;

import blass.academy.models.InfoProducto;
import blass.academy.utils.BaseTest;
import blass.academy.utils.Logs;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExampleTest extends BaseTest {
    @BeforeEach
    void setUp(Page page) {
        Logs.info("Navegando al index");
        page.navigate("/");
    }

    @Test
    void exampleTest(Page page) {
        Logs.info("Verificando el logo");
        page.pause();
        assertThat(page.locator("img.login-logo")).isVisible();
    }

    @Test
    @Disabled("Ejemplo de test fallido")
    void failedTest(Page page) {
        Logs.info("Verificando el logo");
        assertThat(page.locator("img.login-logo")).hasText("Blass");
    }

    @Test
    void deallesProductoTest() {
        final var infoProducto= new InfoProducto(
                "Cartuchera",
                5.62,
                "Conjunto de resaltadores para que tus apuntes destaquen"
        );
        assertEquals(infoProducto,productDetailPage.obtenerInformacionProducto(),"no coincide");
    }
}
