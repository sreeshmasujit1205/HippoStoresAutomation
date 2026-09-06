package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    int retryCount = 0;

    int maximumRetryCount = 1;

    @Override
    public boolean retry(ITestResult result) {

        if (retryCount < maximumRetryCount) {

            retryCount++;

            System.out.println(
                    "Retrying failed test: "
                    + result.getName()
            );

            return true;
        }

        return false;
    }
}