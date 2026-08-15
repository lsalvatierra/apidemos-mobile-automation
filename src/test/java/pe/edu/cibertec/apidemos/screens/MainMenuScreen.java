package pe.edu.cibertec.apidemos.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

import java.time.Duration;

public class MainMenuScreen extends PageObject{
    // Localizadores nativos optimizados con Android UIAutomator
    private final By OPCION_APP = AppiumBy.androidUIAutomator("new UiSelector().text(\"App\")");
    private final By OPCION_ACTIVITY = AppiumBy.androidUIAutomator("new UiSelector().text(\"Activity\")");
    private final By OPCION_CUSTOM_TITLE = AppiumBy.androidUIAutomator("new UiSelector().text(\"Custom Title\")");

    public void navegarACustomTitle() {
        find(OPCION_APP).withTimeoutOf(Duration.ofSeconds(15)).waitUntilVisible().click();
        find(OPCION_ACTIVITY).withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible().click();
        find(OPCION_CUSTOM_TITLE).withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible().click();
    }
}
