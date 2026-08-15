package pe.edu.cibertec.apidemos.steps;

import pe.edu.cibertec.apidemos.screens.CustomTitleScreen;
import pe.edu.cibertec.apidemos.screens.MainMenuScreen;
import net.serenitybdd.annotations.Step;
import static org.junit.Assert.assertEquals;
public class CustomTitleSteps {

    MainMenuScreen mainMenuScreen;
    CustomTitleScreen customTitleScreen;

    @Step("Navegar en la aplicación hasta la pantalla Custom Title")
    public void navegarACustomTitle() {
        mainMenuScreen.navegarACustomTitle();
    }

    @Step("Ingresar el texto '{0}' y presionar el botón de cambio")
    public void cambiarTexto(String texto) {
        customTitleScreen.escribirTextoIzquierdo(texto);
        customTitleScreen.pulsarBotonCambiar();
    }

    @Step("Validar que el texto de la cabecera sea igual a '{0}'")
    public void validarCabecera(String textoEsperado) {
        String textoActual = customTitleScreen.obtenerTextoCabecera();
        assertEquals("El título superior izquierdo no se actualizó", textoEsperado, textoActual);
    }
}
