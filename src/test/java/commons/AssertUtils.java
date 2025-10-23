package commons;

import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AssertUtils {
    private static final Logger logger = LogManager.getLogger(AssertUtils.class);

    // Verify hai giá trị bằng nhau
    public static void verifyEquals(String actual, String expected) {
        try {
            Assert.assertEquals(actual, expected);
            logger.info("Verify PASSED: actual='{}', expected='{}'", actual, expected);
        } catch (AssertionError e) {
            logger.error("Verify FAILED: actual='{}', expected='{}'", actual, expected);
            throw e; // vẫn ném lỗi để TestNG biết test fail
        }
    }

    // Một method khác: verify true/false
    public static void verifyTrue(boolean condition, String message) {
        try {
            Assert.assertTrue(condition, message);
            logger.info("Verify PASSED: {}", message);
        } catch (AssertionError e) {
            logger.error("Verify FAILED: {}", message);
            throw e;
        }
    }
}
