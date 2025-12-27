package com.portfolio.autotests.mobile.screens;

import com.portfolio.autotests.config.TestConfig;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BaseMobileScreen {

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BaseMobileScreen(AndroidDriver driver) {
        this.driver = driver;
        int timeoutSeconds = TestConfig.get().getInt("mobile.timeoutSeconds", 20);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void tap(By locator) {
        clickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement el = visible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected boolean isPresent(By locator) {
        List<WebElement> els = driver.findElements(locator);
        return !els.isEmpty();
    }

    protected boolean tapIfPresent(By locator) {
        try {
            if (isPresent(locator)) {
                driver.findElement(locator).click();
                return true;
            }
        } catch (Exception ignored) {
        }
        return false;
    }
}
