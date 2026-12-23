package stepDefinitions;

import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before("@UI")
    public void launchBrowser() {
        BaseClass.initDriver("chrome");
    }

    @After("@UI")
    public void closeBrowser(Scenario scenario) {
        if (scenario.isFailed() && BaseClass.getDriver() != null) {
            byte[] screenshot = ((TakesScreenshot) BaseClass.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        BaseClass.quitDriver();
    }
}
