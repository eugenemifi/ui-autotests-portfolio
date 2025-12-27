package com.portfolio.autotests.web.tests;

import com.portfolio.autotests.utils.ScreenshotUtils;
import com.portfolio.autotests.web.driver.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseWebTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = WebDriverFactory.create();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (driver != null && result != null && result.getStatus() == ITestResult.FAILURE) {
                ScreenshotUtils.saveScreenshot(
                        (TakesScreenshot) driver,
                        ScreenshotUtils.buildTargetPath("web", result.getTestClass().getName(), result.getMethod().getMethodName())
                );
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
