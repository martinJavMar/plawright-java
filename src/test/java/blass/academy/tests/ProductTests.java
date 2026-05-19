package blass.academy.tests;

import blass.academy.models.InfoProducto;
import blass.academy.pages.Header;
import blass.academy.utils.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductTests extends BaseTest {
    @BeforeEach
    void setUp() {
        loginPage.autenticarse();
    }

    @Test
    void navegarDetalleItemTest() {
        final var infoProductoEsperado= new InfoProducto(
                "Cartuchera",
                5.62,
                "Conjunto de resaltadores para que tus apuntes destaquen"
        );
        assertThat(titleBar.getTitulo()).hasText("Productos");
        productPage.irDetalleItem(infoProductoEsperado.nombre());
        assertAll(
                ()->assertThat(titleBar.getTitulo()).hasText("Detalles del producto"),
                ()->assertEquals(infoProductoEsperado,productDetailPage.obtenerInformacionProducto(),
                        "no coincide")
        );
    }

    @Test
    void navegarSusDatosTest() {
        assertThat(titleBar.getTitulo()).hasText("Productos");
        header.clickCarrito();
        assertThat(titleBar.getTitulo()).hasText("Sus Datos");
    }

    @Test
    void agregarTodosTest() {
        assertThat(productPage.getBtnAgregarCarrito()).hasCount(16); //esperamos que cargue la lista
        productPage.agregarTodosItem();
        assertThat(header.getContadorCarrito()).hasText("16");

    }

    @Test
    void ordenarProductosDescendentesTest() {
        final var nombresEsperado= new String[]{
                "Tijera","Tajador","Set de pinturas","Set de clips","Resaltadores","Paquete de reglas",
                "Organizadores","Mochila","Lapiz","Goma liquida","Goma en Barra","Engrapadora","Corrector",
                "Cinta adhesiva","Cartuchera","Borrador"
        };
        productPage.ordenarProductos("name-desc");
        assertThat(productPage.getNombres()).hasText(nombresEsperado);

    }

    @Test
    void ordenarPrecioAscendenteTest() {
        final var nombresEsperados= new String[]{
                "Lapiz","Goma liquida","Tajador","Cartuchera","Set de clips","Goma en Barra","Paquete de reglas",
                "Engrapadora","Borrador","Resaltadores","Organizadores","Tijera","Corrector","Cinta adhesiva",
                "Set de pinturas","Mochila"
        };
        productPage.ordenarProductos("price-asc");
        assertThat(productPage.getNombres()).hasText(nombresEsperados);
    }
}
