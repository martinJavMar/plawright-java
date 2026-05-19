package blass.academy.pages;

import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CheckOutPage extends BasePage{
    private final Locator btnVolverInicio;
    private final Locator textoHeading;
    private final Locator textoSubHeading;


    public CheckOutPage() {
        btnVolverInicio= page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Volver a Inicio"));
        textoHeading= page.getByTestId("complete-header");
        textoSubHeading= page.getByTestId("complete-subheader");

    }
    public void navigate(){
        Logs.info("Navegando a la pagina de your data");
        navigate("checkout");


    }

    public void haciendoClickBtnInicio(){
        btnVolverInicio.click();
    }

    public Locator getTextoHeading() {
        return textoHeading;
    }

    public Locator getTextoSubHeading() {
        return textoSubHeading;
    }
}
