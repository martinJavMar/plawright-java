package blass.academy.tests;

import blass.academy.utils.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BurgerMenuTests extends BaseTest {
    @BeforeEach
    void setUp() {
        loginPage.autenticarse();
        burgerMenu.open();
    }

    @Test
    void validandoLogoutTest() {
        burgerMenu.clickLogout();
        assertThat(loginPage.getImgBlass()).isVisible();
    }

    @Test
    void validandoAboutTest() {
        assertThat(burgerMenu.getBtnAbout()).hasAttribute("href","https://linktr.ee/blassacademy");
    }
}
