package blass.academy.pages;

import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class BurgerMenu extends BasePage{
    private final Locator btnLogout;
    private final Locator btnAbout;

    public BurgerMenu() {
        btnLogout=page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Logout"));
        btnAbout= page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("About"));

    }

    public void open(){
        new Header().abrirBurgerMenu();
    }

    public void clickLogout(){
        Logs.info("Haciendo click en el boton de logout");
        btnLogout.click();
    }

    public Locator getBtnAbout() {
        return btnAbout;
    }


}
