package pe.edu.cibertec.apidemos.screens;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

import java.time.Duration;

public class CustomTitleScreen extends PageObject {
    private final By INPUT_LEFT_TEXT = By.id("io.appium.android.apis:id/left_text_edit");
    private final By BTN_CHANGE_LEFT = By.id("io.appium.android.apis:id/left_text_button");
    private final By LBL_LEFT_HEADER = By.id("io.appium.android.apis:id/left_text");

    public void escribirTextoIzquierdo(String texto) {
        find(INPUT_LEFT_TEXT).withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible().clear();
        find(INPUT_LEFT_TEXT).sendKeys(texto);
    }

    public void pulsarBotonCambiar() {
        find(BTN_CHANGE_LEFT).withTimeoutOf(Duration.ofSeconds(10)).waitUntilClickable().click();
    }

    public String obtenerTextoCabecera() {
        return find(LBL_LEFT_HEADER).withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible().getText();
    }
}
