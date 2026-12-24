package restassuredapi;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class BaseTest {
    protected final Logger log = LogManager.getLogger(getClass());

    @BeforeMethod
    public void beforeTest(Method method) {
        log.info("Starting test: {}", method.getName());
    }

    @AfterMethod
    public void afterTest(Method method) {
        log.info("Finished test: {}", method.getName());
    }
}
