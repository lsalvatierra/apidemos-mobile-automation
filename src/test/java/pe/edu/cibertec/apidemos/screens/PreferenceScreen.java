package pe.edu.cibertec.apidemos.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
public class PreferenceScreen extends PageObject {

    private static final By OPTION_PREFERENCE_DEPENDENCIES = AppiumBy.accessibilityId("3. Preference dependencies");

    public void irAPreferenceDependencies() {
        find(OPTION_PREFERENCE_DEPENDENCIES).waitUntilVisible().click();
    }
}
