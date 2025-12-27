package com.portfolio.autotests.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

/**
 * First-run onboarding screens can appear depending on app version/device state.
 * This helper tries to skip/dismiss onboarding if present.
 */
public class OnboardingScreen extends BaseMobileScreen {

    private static final By SKIP_BUTTON = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private static final By FORWARD_BUTTON = AppiumBy.id("org.wikipedia:id/fragment_onboarding_forward_button");
    private static final By DONE_BUTTON = AppiumBy.id("org.wikipedia:id/fragment_onboarding_done_button");

    public OnboardingScreen(AndroidDriver driver) {
        super(driver);
    }

    public void dismissIfPresent() {
        // Best-effort: try known onboarding controls.
        for (int i = 0; i < 6; i++) {
            if (tapIfPresent(SKIP_BUTTON)) {
                return;
            }
            if (tapIfPresent(DONE_BUTTON)) {
                return;
            }
            if (tapIfPresent(FORWARD_BUTTON)) {
                // continue loop to handle multi-step onboarding
                continue;
            }
            // Nothing to dismiss
            return;
        }
    }
}
