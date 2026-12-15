package utilityClasses.mapkeys;

import testSetup.configreader.ConfigReader;

public class Maps {
    public static final String getBaseUrlAlza() {
        return returnConfig("base.url.alza");
    }

    public static final String getDeviceTypeToLookFor() {
        return returnConfig("device.to.look.for");
    }

    public static final String getSpecificDevice() {
        return returnConfig("specific.device");
    }

    public static String getPracticeStoreBaseUrl() {
        return new ConfigReader().getRequiredProperty("practice.base.url");
    }

    public static String getPracticeSearchTestDataPath() {
        return new ConfigReader().getRequiredProperty("practice.search.test.data.path");
    }

    public static String getPracticePurchaseSearchTerm() {
        return new ConfigReader().getRequiredProperty("practice.purchase.search.term");
    }

    public static final String returnConfig(String str) {
        return new ConfigReader().getPropertyValue(str);
    }

    public static final String basicSpiceTestPath() {
        return returnConfig("basic.spice.test.json.path");
    }

    public static final String basicSpiceTestPath2() {
        return returnConfig("basic.spice.test.json.path2");
    }


}
