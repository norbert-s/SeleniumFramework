package testdata;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.File;
import java.io.IOException;
import java.util.List;

public abstract class TestDataProvider {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public synchronized <T> Object[][] testDataProvider(List<T> testDataList) {
        if (testDataList == null || testDataList.isEmpty()) {
            throw new IllegalArgumentException("Test data must contain at least one case");
        }
        Object[][] testDataArray = new Object[testDataList.size()][1];
        for (int i = 0; i < testDataList.size(); i++) {
            if (testDataList.get(i) == null) {
                throw new IllegalArgumentException("Test data case at index " + i + " must not be null");
            }
            testDataArray[i][0] = testDataList.get(i);
        }
        return testDataArray;
    }

    synchronized <T> List<T> loadTestData(String testDataPath, Class<T> testDataClass) throws IOException {
        if (testDataPath == null || testDataPath.isBlank()) {
            throw new IllegalArgumentException("Test data path must not be blank");
        }
        if (testDataClass == null) {
            throw new IllegalArgumentException("Test data class must not be null");
        }
        File file = new File(testDataPath);
        if (!file.isFile()) {
            throw new IOException("Test data file does not exist: " + file.getAbsolutePath());
        }
        CollectionType collectionType = OBJECT_MAPPER.getTypeFactory()
                .constructCollectionType(List.class, testDataClass);
        return OBJECT_MAPPER.readValue(file, collectionType);
    }
}
