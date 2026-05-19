package blass.academy.pages;

import blass.academy.models.InfoUsuario;
import blass.academy.utils.Logs;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;


public class YourDataPage extends BasePage{
   private final Locator inputNombre;
   private final Locator inputApellido;
   private final Locator inputCorreo;
   private final Locator btnContinuar;
   private final Locator btnCancelar;
   private final Locator mensajeError;


    public YourDataPage() {
        btnCancelar = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancelar"));
        inputNombre=page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombre"));
        inputApellido=page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Apellido"));
        inputCorreo=page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Correo electrónico"));
        btnContinuar= page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continuar"));
        mensajeError=page.getByTestId("error");
    }

    public void navigate(){
        Logs.info("Navegando a la pagina de your data");
        navigate("your-data");


    }

    public void clickBtnCancelar(){
        Logs.info("Presinando el btn Cancelar");
        btnCancelar.click();
    }

    public void rellenarFormulario(InfoUsuario infoUsuario){
        Logs.info("Escribiendo el nombre");
        inputNombre.fill(infoUsuario.nombre());

        Logs.info("Escribiendo el apellido");
        inputApellido.fill(infoUsuario.apellido());


        Logs.info("Escribiendo el correo");
        inputCorreo.fill(infoUsuario.correo());

        Logs.info("Presionando el boton de continuar");
        btnContinuar.click();
    }

    public Locator getMensajeError() {
        return mensajeError;
    }
}
