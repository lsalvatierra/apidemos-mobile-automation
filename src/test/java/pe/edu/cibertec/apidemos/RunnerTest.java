package pe.edu.cibertec.apidemos;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        plugin = {"pretty"},
        features = "src/test/resources/features",
        glue = "pe.edu.cibertec.apidemos.definitions",
        tags = "@Regresion"
)
public class RunnerTest {
}
