package pe.edu.cibertec.apidemos.definitions;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Steps;
import pe.edu.cibertec.apidemos.steps.CustomTitleSteps;

public class CustomTitleDefinitions {

    @Steps
    CustomTitleSteps customTitleSteps;

    @Dado("que el usuario abre la aplicación y navega a Custom Title")
    public void abrirYNavegar() {
        customTitleSteps.navegarACustomTitle();
    }

    @Cuando("ingresa el nuevo texto {string} y pulsa cambiar")
    public void ingresarTextoYCambiar(String texto) {
        customTitleSteps.cambiarTexto(texto);
    }

    @Entonces("el título superior izquierdo debe mostrar {string}")
    public void validarTitulo(String textoEsperado) {
        customTitleSteps.validarCabecera(textoEsperado);
    }
}
