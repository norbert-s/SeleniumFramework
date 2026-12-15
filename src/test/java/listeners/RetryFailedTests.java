package listeners;

import lombok.extern.slf4j.Slf4j;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import testSetup.context.TestInvocationAttempts;
import testSetup.setters.EnvironmentVariables;

@Slf4j
public class RetryFailedTests implements IRetryAnalyzer {
    @Override
    public synchronized boolean retry(ITestResult iTestResult) {
        int maxTry = EnvironmentVariables.setRetryNumberOfTimes();
        if (maxTry < 0) {
            maxTry = 0;
        }
        if (maxTry > 3) {
            log.warn("Max retry number is 3. Setting it to 3 even though it was {}", maxTry);
            maxTry = 3;
        }
        String key = TestInvocationAttempts.key(iTestResult);
        int currentRetryAttempt = TestInvocationAttempts.retryAttempt(key);
        if (!iTestResult.isSuccess() && currentRetryAttempt < maxTry) {
            int nextAttempt = TestInvocationAttempts.nextRetryAttempt(key);
            log.warn("Retrying {} at retryAttempt={}", iTestResult.getName(), nextAttempt);
            return true;
        }
        TestInvocationAttempts.clear(key);
        return false;
    }
}

