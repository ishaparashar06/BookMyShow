package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import base.ConfigLoader;
import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtils;

public class Hooks {
	@Before
	public void setUp() {
		String browser = ConfigLoader.getProperty("browser");
		DriverSetup.initDriver(browser);
		DriverSetup.getDriver().get(ConfigLoader.getProperty("baseUrl"));
	}
	
	@After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotPath = ScreenshotUtils.captureScreenshot(scenario.getName().replace(" ", "_"));
            System.out.println("Screenshot saved at: " + screenshotPath);
            try {
                byte[] screenshotBytes = ((TakesScreenshot) DriverSetup.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshotBytes, "image/png", scenario.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        DriverSetup.quitDriver();
    }

}
