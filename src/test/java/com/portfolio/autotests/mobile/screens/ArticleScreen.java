package com.portfolio.autotests.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ArticleScreen extends BaseMobileScreen {

    private static final By TITLE = AppiumBy.id("org.wikipedia:id/view_page_title_text");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public ArticleScreen waitUntilLoaded() {
        visible(TITLE);
        return this;
    }

    public String titleText() {
        return visible(TITLE).getText();
    }
}
