package com.portfolio.autotests.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchScreen extends BaseMobileScreen {

    private static final By SEARCH_INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");
    private static final By RESULT_TITLE = AppiumBy.id("org.wikipedia:id/page_list_item_title");

    // Empty state (IDs can differ slightly between versions; keep a small fallback list)
    private static final By EMPTY_MESSAGE_1 = AppiumBy.id("org.wikipedia:id/search_empty_message");
    private static final By EMPTY_MESSAGE_2 = AppiumBy.id("org.wikipedia:id/search_empty_text");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen waitUntilLoaded() {
        visible(SEARCH_INPUT);
        return this;
    }

    public SearchScreen search(String query) {
        type(SEARCH_INPUT, query);
        return this;
    }

    public ArticleScreen openResultByExactTitle(String title) {
        // Prefer exact match by title (stable for well-known articles)
        By exact = AppiumBy.xpath("//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='" + title + "']");
        tap(exact);
        return new ArticleScreen(driver).waitUntilLoaded();
    }

    public ArticleScreen openFirstResult() {
        List<WebElement> results = driver.findElements(RESULT_TITLE);
        if (results.isEmpty()) {
            throw new AssertionError("No search results found to open");
        }
        results.get(0).click();
        return new ArticleScreen(driver).waitUntilLoaded();
    }

    public boolean isEmptyStateVisible() {
        return isPresent(EMPTY_MESSAGE_1) || isPresent(EMPTY_MESSAGE_2);
    }

    public void waitForEmptyState() {
        // Wait until any known empty-state message appears
        try {
            visible(EMPTY_MESSAGE_1);
        } catch (Exception ignored) {
            visible(EMPTY_MESSAGE_2);
        }
    }
}
