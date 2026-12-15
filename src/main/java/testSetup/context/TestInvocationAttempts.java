package testSetup.context;

import org.testng.ITestResult;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class TestInvocationAttempts {
    private static final ConcurrentMap<String, InvocationState> INVOCATIONS = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, AtomicInteger> INVOCATION_NUMBERS = new ConcurrentHashMap<>();

    private TestInvocationAttempts() {
    }

    public static String key(String methodName, Object[] parameters, String browser) {
        TestExecutionIdentity identity = findExecutionIdentity(parameters);
        String identityKey = identity == null
                ? Arrays.deepToString(parameters)
                : identity.getTestId() + "|" + identity.getDatasetId();
        String selectedBrowser = browser == null || browser.isBlank()
                ? "CHROME"
                : browser.toUpperCase(Locale.ROOT);
        return methodName + "|" + selectedBrowser + "|" + identityKey;
    }

    public static String key(ITestResult result) {
        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");
        return key(result.getMethod().getQualifiedName(), result.getParameters(), browser);
    }

    public static int retryAttempt(String key) {
        InvocationState state = INVOCATIONS.get(key);
        return state == null ? 0 : state.retryAttempt;
    }

    public static int nextRetryAttempt(String key) {
        return INVOCATIONS.compute(key, (ignored, state) -> {
            if (state == null) {
                throw new IllegalStateException("Cannot retry a test invocation before it starts");
            }
            state.retryAttempt++;
            return state;
        }).retryAttempt;
    }

    public static Invocation begin(String key) {
        InvocationState state = INVOCATIONS.compute(key, (ignored, current) -> {
            if (current != null && current.retryAttempt > 0) {
                return current;
            }
            int invocationNumber = INVOCATION_NUMBERS
                    .computeIfAbsent(key, unused -> new AtomicInteger())
                    .incrementAndGet();
            return new InvocationState(invocationNumber);
        });
        return new Invocation(state.invocationNumber, state.retryAttempt);
    }

    public static void clear(String key) {
        INVOCATIONS.remove(key);
    }

    private static TestExecutionIdentity findExecutionIdentity(Object[] parameters) {
        if (parameters == null) {
            return null;
        }
        for (Object parameter : parameters) {
            if (parameter instanceof TestExecutionIdentity identity) {
                return identity;
            }
        }
        return null;
    }

    public record Invocation(int invocationNumber, int retryAttempt) {
    }

    private static final class InvocationState {
        private final int invocationNumber;
        private int retryAttempt;

        private InvocationState(int invocationNumber) {
            this.invocationNumber = invocationNumber;
        }
    }
}
