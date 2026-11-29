package testSetup.deviceSetup;


import org.openqa.selenium.firefox.FirefoxOptions;
import testSetup.setters.EnvironmentVariables;

public class FirefoxDeviceSetup {

    public static FirefoxOptions driverBuilder() throws Exception {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--width=1920", "--height=1200");
        if (EnvironmentVariables.getHeadless()) {
            firefoxOptions.addArguments("--headless");
        }
        return firefoxOptions;
    }
}


