package blass.academy.utils;

import blass.academy.listeners.EvidenceExtension;
import blass.academy.listeners.GlobalEvidenceCleaner;
import blass.academy.pages.*;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

@UsePlaywright(CustomOptions.class)
@ExtendWith({EvidenceExtension.class, GlobalEvidenceCleaner.class})
public class BaseTest {
    protected LoginPage loginPage;
    protected Header header;
    protected BurgerMenu burgerMenu;
    protected Footer footer;
    protected YourDataPage yourDataPage;
    protected ProductDetailPage productDetailPage;
    protected TitleBar titleBar;
    protected CheckOutPage checkOutPage;
    protected ProductPage productPage;

    @BeforeEach
    void masterSetUp(Page page) {
        Logs.debug("Agregando el page al provider");
        PageProvider.setPage(page);

        initPages();
    }

    private  void initPages(){
        loginPage= new LoginPage();
        header= new Header();
        burgerMenu= new BurgerMenu();
        footer= new Footer();
        yourDataPage= new YourDataPage();
        productDetailPage= new ProductDetailPage();
        titleBar= new TitleBar();
        checkOutPage=new CheckOutPage();
        productPage= new ProductPage();
    }
}
