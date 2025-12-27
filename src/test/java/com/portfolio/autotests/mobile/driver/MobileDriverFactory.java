package com.portfolio.autotests.mobile.driver;

import com.portfolio.autotests.config.TestConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.time.Duration;

public final class MobileDriverFactory {

    private MobileDriverFactory() {
    }

    public static AndroidDriver create() {
        TestConfig cfg = TestConfig.get();

        String serverUrl = cfg.getString("appium.serverUrl", "http://127.0.0.1:4723/");
        String platformName = cfg.getString("appium.platformName", "Android");
        String automationName = cfg.getString("appium.automationName", "UiAutomator2");

        String deviceName = cfg.getString("appium.deviceName", "Android Emulator");
        String platformVersion = cfg.getString("appium.platformVersion", "");

        String appPackage = cfg.getString("appium.appPackage", "org.wikipedia");
        String appActivity = cfg.getString("appium.appActivity", "org.wikipedia.main.MainActivity");
        String appWaitActivity = cfg.getString("appium.appWaitActivity", "");

        boolean noReset = cfg.getBoolean("appium.noReset", false);
        boolean fullReset = cfg.getBoolean("appium.fullReset", false);
        boolean autoGrantPermissions = cfg.getBoolean("appium.autoGrantPermissions", true);
        int newCommandTimeoutSeconds = cfg.getInt("appium.newCommandTimeoutSeconds", 120);

        String appPath = cfg.getString("appium.app", "").trim();

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(platformName)
                .setAutomationName(automationName)
                .setDeviceName(deviceName)
                .setPlatformVersion(platformVersion)
                .setAppPackage(appPackage)
                .setAppActivity(appActivity)
                .setNoReset(noReset)
                .setFullReset(fullReset)
                .setAutoGrantPermissions(autoGrantPermissions)
                .setNewCommandTimeout(Duration.ofSeconds(newCommandTimeoutSeconds));

        if (!appWaitActivity.isBlank()) {
            options.setAppWaitActivity(appWaitActivity);
        }
        if (!appPath.isBlank()) {
            // Appium expects an absolute path to the APK on the machine where Appium server runs
            options.setApp(appPath);
        }

        try {
            AndroidDriver driver = new AndroidDriver(new URL(serverUrl), options);
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            return driver;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to start Appium session. serverUrl=" + serverUrl, e);
        }
    }
}
