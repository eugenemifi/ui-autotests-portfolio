package com.portfolio.autotests.mobile.tests;

import com.portfolio.autotests.mobile.driver.MobileDriverFactory;
import com.portfolio.autotests.utils.ScreenshotUtils;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = MobileDriverFactory.create();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (driver != null && result != null && result.getStatus() == ITestResult.FAILURE) {
                ScreenshotUtils.saveScreenshot(
                        (TakesScreenshot) driver,
                        ScreenshotUtils.buildTargetPath("mobile", result.getTestClass().getName(), result.getMethod().getMethodName())
                );
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
