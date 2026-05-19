package blass.academy.pages;

import com.microsoft.playwright.Locator;

public class TitleBar extends BasePage{
    private final Locator titulo;

    public TitleBar() {
        titulo=page.getByTestId("title");
    }

    public Locator getTitulo() {
        return titulo;
    }
}
