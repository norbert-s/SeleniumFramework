package testdata;

import org.testng.annotations.DataProvider;
import utilityClasses.mapkeys.Maps;

import java.io.IOException;
import java.util.List;

public class PracticeStoreDataProvider extends TestDataProvider {
    @DataProvider(name = "practiceSearchCases", parallel = true)
    public Object[][] practiceSearchCases() throws IOException {
        List<PracticeSearchCase> cases = loadTestData(
                Maps.getPracticeSearchTestDataPath(), PracticeSearchCase.class);
        return testDataProvider(cases);
    }
}
