package testdata;

import testSetup.context.TestExecutionIdentity;

public record PracticeSearchCase(
        String testId,
        String datasetId,
        String query,
        Boolean resultsExpected
) implements TestExecutionIdentity {
    public PracticeSearchCase {
        if (testId == null || testId.isBlank()) {
            throw new IllegalArgumentException("Search testId must not be blank");
        }
        if (datasetId == null || datasetId.isBlank()) {
            throw new IllegalArgumentException("Search datasetId must not be blank");
        }
        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException("Search query must not be blank");
        }
        if (resultsExpected == null) {
            throw new IllegalArgumentException("Expected search result state must be provided");
        }
    }

    @Override
    public String getTestId() {
        return testId;
    }

    @Override
    public String getDatasetId() {
        return datasetId;
    }
}
