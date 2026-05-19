package blass.academy.pages;

import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class Header extends BasePage{
    private final Locator menuHambueguesa;
    private final Locator contadorCarrito;
    private final Locator btnCarrito;


    public Header() {
        menuHambueguesa=page.getByTestId("react-burger-menu-btn");
        contadorCarrito= page.getByTestId("cart-count");
        btnCarrito= page.getByTestId("shopping-cart-link");

    }

    public void abrirBurgerMenu(){
        Logs.info("Abriendo el burger menu");
        menuHambueguesa.click();
    }

    public Locator getContadorCarrito() {
        return contadorCarrito;
    }

    public void clickCarrito(){
        Logs.info("Dando click a boton checkout");
        btnCarrito.click();
    }
}
