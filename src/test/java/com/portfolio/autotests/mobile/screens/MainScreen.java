package com.portfolio.autotests.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class MainScreen extends BaseMobileScreen {

    private static final By SEARCH_CONTAINER = AppiumBy.id("org.wikipedia:id/search_container");

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    public MainScreen waitUntilLoaded() {
        visible(SEARCH_CONTAINER);
        return this;
    }

    public boolean isSearchVisible() {
        return visible(SEARCH_CONTAINER).isDisplayed();
    }

    public SearchScreen openSearch() {
        tap(SEARCH_CONTAINER);
        return new SearchScreen(driver).waitUntilLoaded();
    }
}
