package com.portfolio.autotests.web.pages;

import com.portfolio.autotests.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Portal page: https://www.wikipedia.org/
 */
public class WikipediaHomePage extends BaseWebPage {

    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_INPUT_FALLBACK = By.cssSelector("input[type='search'], input[name='search']");

    private static final By ENGLISH_LINK_ID = By.id("js-link-box-en");
    private static final By ENGLISH_LINK_FALLBACK = By.cssSelector("a[lang='en'][href*='en.wikipedia.org'], a[href*='en.wikipedia.org']");

    public WikipediaHomePage(WebDriver driver) {
        super(driver);
    }

    public WikipediaHomePage open() {
        String baseUrl = TestConfig.get().getString("web.baseUrl", "https://www.wikipedia.org/");
        driver.get(baseUrl);
        return this;
    }

    public boolean isSearchVisible() {
        try {
            return visible(SEARCH_INPUT).isDisplayed();
        } catch (Exception e) {
            return visible(SEARCH_INPUT_FALLBACK).isDisplayed();
        }
    }

    public WikipediaEnMainPage openEnglish() {
        // Try the stable ID first, then fallback to a generic selector.
        try {
            click(ENGLISH_LINK_ID);
        } catch (Exception e) {
            click(ENGLISH_LINK_FALLBACK);
        }
        return new WikipediaEnMainPage(driver).waitUntilLoaded();
    }
}
