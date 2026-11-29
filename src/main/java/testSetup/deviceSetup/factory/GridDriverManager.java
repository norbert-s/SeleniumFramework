package testSetup.deviceSetup.factory;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import testSetup.constants.TypesOfBrowsers;
import testSetup.deviceSetup.ChromeDeviceSetup;
import testSetup.deviceSetup.EdgeDeviceSetup;
import testSetup.deviceSetup.FirefoxDeviceSetup;
import testSetup.deviceSetup.SafariDeviceSetup;
import testSetup.setters.EnvironmentVariables;

import java.net.URI;

public class GridDriverManager extends DriverManager {
    private final TypesOfBrowsers browser;

    public GridDriverManager(TypesOfBrowsers browser) {
        this.browser = java.util.Objects.requireNonNull(browser, "Browser must not be null");
    }

    @Override
    public WebDriver createDriver() throws Exception {
        Capabilities capabilities = switch (browser) {
            case CHROME -> ChromeDeviceSetup.settingUpDevices();
            case FIREFOX -> FirefoxDeviceSetup.driverBuilder();
            case EDGE -> EdgeDeviceSetup.driverBuilder();
            case SAFARI -> SafariDeviceSetup.driverBuilder();
        };
        driver = new RemoteWebDriver(URI.create(EnvironmentVariables.getGridUrl()).toURL(), capabilities);
        return driver;
    }
}
