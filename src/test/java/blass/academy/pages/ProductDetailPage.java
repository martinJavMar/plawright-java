package blass.academy.pages;

import blass.academy.models.InfoProducto;
import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

public class ProductDetailPage extends BasePage{

    private final Locator btnAtras;
    private final Locator nombreProducto;
    private final Locator detallesProducto;
    private final Locator precioProducto;
    private final Locator btnAgregar;


    public ProductDetailPage() {
        btnAtras= page.getByTestId("back-to-products");
        nombreProducto= page.getByTestId("inventory-details-name");
        detallesProducto= page.getByTestId("inventory-details-desc");
        precioProducto= page.getByTestId("inventory-details-price");
        btnAgregar=page.getByTestId("add-to-cart-button");


    }

    public void navigate(int index){
        Logs.info("Navegando a la pagina de Product Detail con index %d",index);
        navigate("product/"+index);
        
    }

    public void clickBotonAtras(){
        Logs.info("Haciendo click en el boton atras");
        btnAtras.click();
    }

   public InfoProducto obtenerInformacionProducto(){
        final var nombre= nombreProducto.textContent();
        final var detalles= detallesProducto.textContent();
        final var precio=Double.parseDouble(precioProducto.textContent().replace("$",""));
        return new InfoProducto(nombre,precio,detalles);

   }

   public void agregarCarrito(){
        Logs.info("Agregar al carrito");
        btnAgregar.click();
   }
}
