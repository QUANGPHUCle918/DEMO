package testcase;

import commons.AssertUtils;
import commons.CommonInterface;
import commons.FormPageInterface;
import commons.SleepUtils;
import org.testng.annotations.Test;

public class FlowToElementsTest implements CommonInterface {

    @Test
    public void testDemo() {
        System.out.println("Base URL: " + BASE_URL);
        SleepUtils.sleepInSeconds(1);
        String actual = "Yes";
        String expected = "Yes";
        AssertUtils.verifyEquals(actual, expected);
        System.out.println("Submit button: " + FormPageInterface.SUBMIT_BUTTON);
    }
}
