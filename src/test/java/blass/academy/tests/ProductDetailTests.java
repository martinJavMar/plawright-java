package blass.academy.tests;

import blass.academy.models.InfoProducto;
import blass.academy.utils.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductDetailTests extends BaseTest {
    @BeforeEach
    void setUp() {
        loginPage.autenticarse();
        productDetailPage.navigate(5);
    }

    @Test
    void navegacionProductosTest() {
        assertThat(titleBar.getTitulo()).hasText("Detalles del producto");
        productDetailPage.clickBotonAtras();
        assertThat(titleBar.getTitulo()).hasText("Productos");
    }

    @Test
    void informacionProductoTest() {
        final var infoProducto= new InfoProducto(
                "Cartuchera",
                5.62,
                "Conjunto de resaltadores para que tus apuntes destaquen"
        );
        assertEquals(infoProducto,productDetailPage.obtenerInformacionProducto(),"no coincide");
    }

    @Test
    void agregarCarritoTest() {
        productDetailPage.agregarCarrito();
        assertThat(header.getContadorCarrito()).hasText("1");
    }
}
