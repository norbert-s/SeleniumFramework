package testSetup.context;

public record TestExecutionContext(
        String runId,
        String testId,
        String datasetId,
        String jiraId,
        String testName,
        String browser,
        int invocationNumber,
        int retryAttempt,
        String invocationId
) {
    public static TestExecutionContext create(
            String runId,
            String testId,
            String datasetId,
            String jiraId,
            String testName,
            String browser
    ) {
        return create(runId, testId, datasetId, jiraId, testName, browser, 1, 0);
    }

    public static TestExecutionContext create(
            String runId,
            String testId,
            String datasetId,
            String jiraId,
            String testName,
            String browser,
            int retryAttempt
    ) {
        return create(runId, testId, datasetId, jiraId, testName, browser, 1, retryAttempt);
    }

    public static TestExecutionContext create(
            String runId,
            String testId,
            String datasetId,
            String jiraId,
            String testName,
            String browser,
            int invocationNumber,
            int retryAttempt
    ) {
        String invocationId = String.join("__",
                safeSegment(runId),
                safeSegment(browser),
                safeSegment(testName),
                safeSegment(testId),
                "dataset-" + safeSegment(datasetId),
                "invocation-" + invocationNumber,
                "retry-" + retryAttempt);
        return new TestExecutionContext(
                runId, testId, datasetId, jiraId, testName, browser,
                invocationNumber, retryAttempt, invocationId);
    }

    private static String safeSegment(String value) {
        if (value == null || value.isBlank()) {
            return "none";
        }
        String hash = Integer.toUnsignedString(value.hashCode(), 36);
        String safe = value.replaceAll("[^A-Za-z0-9._-]", "_");
        if (safe.length() > 24) {
            safe = safe.substring(0, 24);
        }
        return safe + "-" + hash;
    }
}
