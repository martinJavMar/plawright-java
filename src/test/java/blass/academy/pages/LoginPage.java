package blass.academy.pages;

import blass.academy.models.Credencial;
import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage extends BasePage{

    private final Locator inputUsuario;
    private final Locator inputPass;
    private final Locator btnLogin;
    private final Locator mensajeError;
    private final Locator imgBlass;
    private final Locator usernameLis;
    private final Locator password;


    public LoginPage() {
        inputUsuario= page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username"));
        inputPass= page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
        btnLogin= page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        mensajeError= page.getByTestId("error");
        imgBlass=page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("Blass Academy Logo"));




        //listas
        usernameLis= page.getByTestId("login-credentials").getByRole(AriaRole.PARAGRAPH);
        password= page.getByTestId("login-password").getByRole(AriaRole.PARAGRAPH);

    }

    public void navigate(){
        Logs.info("Navegando a la pagina de Logon");
        navigate("");
    }

    public void autenticarse(){
        navigate();
        rellenarFormulario(new Credencial("standard_user","secret_blass_academy"));

    }

    public void rellenarFormulario(Credencial credencial){
        Logs.info("Escribiendo usuario");
        inputUsuario.fill(credencial.usuario());

        Logs.info("Escribiendo clave");
        inputPass.fill(credencial.clave());

        Logs.info("Haciendo click en el btn Login");
        btnLogin.click();
    }

    public Locator getMensajeError() {
        return mensajeError;
    }

    public Locator getImgBlass() {
        return imgBlass;
    }

    public Locator getUsernameLis() {
        return usernameLis;
    }

    public Locator getPassword() {
        return password;
    }
}
