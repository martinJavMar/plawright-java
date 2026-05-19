package blass.academy.tests;

import blass.academy.models.RedSocial;
import blass.academy.utils.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FooterTests extends BaseTest {
    @BeforeEach
    void setUp() {
        loginPage.autenticarse();
    }

    @Test
    void footerTest() {
        final var redesEsperadas= List.of(
                new RedSocial("YouTube","https://www.youtube.com/@blassx31"),
                new RedSocial("Instagram","https://www.instagram.com/blassx31"),
                new RedSocial("LinkedIn","https://www.linkedin.com/company/blassx31"),
                new RedSocial("Tiktok","https://tiktok.com/@blassx31"),
                new RedSocial("Facebook","https://www.facebook.com/blassx31")

        );
        assertThat(footer.getRedesSociales()).hasCount(redesEsperadas.size());
        assertEquals(redesEsperadas,footer.obtenerRedesActuales(),"no coinciden");
    }

    @Test
    void validamdoTextoDisclaimerTest() {
        assertThat(footer.getDisclaimer()).hasText("© Blass Academy. Todos los derechos Reservados");
    }
}
