package blass.academy.pages;

import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductPage extends BasePage{

    private final Locator cards;
    private final Locator btnAgregarCarrito;
    public final Locator select;
    public final Locator nombres;

    private Locator obtenerCard(String valor){
        return cards.filter(new Locator.FilterOptions().setHas(
                page.getByText(valor,new Page.GetByTextOptions().setExact(true))
        ));
    }

    private Locator obtenerImagen(String valor){
        return obtenerCard(valor).getByTestId("inventory-item-img");
    }

    public ProductPage() {

        cards=page.locator(".inventory-item");
        btnAgregarCarrito=page.getByTestId("inventory-item-button");
        select=page.getByTestId("products-select");
        nombres=page.getByTestId("inventory-item-name");

    }

    public void irDetalleItem(String nombreProducto){
        Logs.info("Navegando al detalle del item %s", nombreProducto);
        obtenerImagen(nombreProducto).click();
    }

    public void agregarTodosItem(){
        Logs.info("Agregando todos los items al carrito");
        btnAgregarCarrito.all().forEach(Locator::click);
    }

    public void ordenarProductos(String valor){
        Logs.info("Ordenando los productos usando %s", valor);
        select.selectOption(valor);
    }

    public Locator getBtnAgregarCarrito() {
        return btnAgregarCarrito;
    }

    public Locator getNombres() {
        return nombres;
    }
}
