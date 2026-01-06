package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger logger = LogManager.getLogger(RetryAnalyzer.class);

    // Maximum number of retry attempts
    private int maxRetryCount = 2; // Retry 2 times, total attempts = 3
    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            logger.debug("Retrying test '{}' ({}/{})", result.getName(), retryCount, maxRetryCount);
            return true; // retry the test
        }
        logger.debug("Test '{}' failed after {} attempts", result.getName(), retryCount + 1);
        return false; // no more retries
    }
}
