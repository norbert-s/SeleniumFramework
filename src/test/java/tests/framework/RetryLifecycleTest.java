package tests.framework;

import listeners.RetryFailedTests;
import org.testng.TestNG;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import testSetup.context.TestExecutionContext;
import testSetup.context.TestExecutionContextHolder;
import testSetup.context.TestInvocationAttempts;
import testSetup.deviceSetup.listeners.TestListener;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;
import static testSetup.setters.Settings.RETRY_FAILED;

public class RetryLifecycleTest {
    @Test(groups = {"smoke"})
    public void failedAttemptKeepsItsRetryCountUntilTheFinalResult() {
        FailingTest.attempts.clear();
        String previousRetryLimit = System.setProperty(RETRY_FAILED, "1");
        try {
            TestNG testng = new TestNG(false);
            testng.setTestClasses(new Class<?>[]{FailingTest.class});
            testng.addListener(new TestListener());
            testng.run();

            assertEquals(FailingTest.attempts, List.of(0, 1));
            assertTrue(testng.hasFailure());
        } finally {
            if (previousRetryLimit == null) {
                System.clearProperty(RETRY_FAILED);
            } else {
                System.setProperty(RETRY_FAILED, previousRetryLimit);
            }
        }
    }

    public static class FailingTest {
        private static final List<Integer> attempts = new ArrayList<>();

        @BeforeMethod
        public void startInvocation(Method method) {
            String methodName = method.getDeclaringClass().getName() + "." + method.getName();
            String key = TestInvocationAttempts.key(methodName, new Object[0], "CHROME");
            TestInvocationAttempts.Invocation invocation = TestInvocationAttempts.begin(key);
            TestExecutionContextHolder.set(TestExecutionContext.create(
                    "retry-lifecycle-test", methodName, null, null, method.getName(), "CHROME",
                    invocation.invocationNumber(), invocation.retryAttempt()));
        }

        @Test(retryAnalyzer = RetryFailedTests.class)
        public void failsTwice() {
            attempts.add(TestExecutionContextHolder.get().retryAttempt());
            // Let the nested suite exit even if the configured retry limit regresses.
            if (attempts.size() <= 2) {
                fail("Intentional failure");
            }
        }

        @AfterMethod(alwaysRun = true)
        public void clearContext() {
            TestExecutionContextHolder.clear();
        }
    }
}
