package tests.framework;

import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import testSetup.deviceSetup.ChromeDeviceSetup;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.testng.Assert.assertNotSame;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

public class ChromeDeviceSetupTest {
    @Test(groups = {"smoke"})
    public void parallelChromeOptionsAreIndependentAndHaveNoNullArguments() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(8);
        try {
            List<ChromeOptions> options = new ArrayList<>();
            List<java.util.concurrent.Future<ChromeOptions>> futures = new ArrayList<>();
            for (int i = 0; i < 32; i++) {
                futures.add(executor.submit(ChromeDeviceSetup::settingUpDevices));
            }
            for (var future : futures) {
                options.add(future.get());
            }

            for (int i = 0; i < options.size(); i++) {
                ChromeOptions current = options.get(i);
                assertNotNull(current.getCapability("goog:chromeOptions"));
                Object arguments = ((java.util.Map<?, ?>) current.getCapability("goog:chromeOptions"))
                        .get("args");
                assertTrue(arguments instanceof List<?>);
                assertTrue(((List<?>) arguments).stream().allMatch(java.util.Objects::nonNull));
                for (int j = i + 1; j < options.size(); j++) {
                    assertNotSame(current, options.get(j));
                }
            }
        } finally {
            executor.shutdownNow();
        }
    }
}
