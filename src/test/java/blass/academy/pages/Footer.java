package blass.academy.pages;

import blass.academy.models.RedSocial;
import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;

import java.util.List;

public class Footer extends  BasePage{
    private final Locator redesSociales;
    private final Locator disclaimer;

    public Footer() {
        redesSociales= page.locator(".social-button");
        disclaimer= page.getByTestId("disclaimer");
    }

    public List<RedSocial> obtenerRedesActuales(){
        Logs.info("Obteniendo las redes sociales");
        page.waitForCondition(()->!redesSociales.all().isEmpty());
        return redesSociales.all()
                .stream()
                .map(locator -> new RedSocial(
                        locator.getAttribute("aria-label"),
                        locator.getAttribute("href")
                ))
                .toList();
    }

    public Locator getRedesSociales() {
        return redesSociales;
    }

    public Locator getDisclaimer() {
        return disclaimer;
    }
}
