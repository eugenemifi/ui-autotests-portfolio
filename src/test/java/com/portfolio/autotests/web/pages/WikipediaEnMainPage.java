package com.portfolio.autotests.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WikipediaEnMainPage extends BaseWebPage {

    private static final String URL = "https://en.wikipedia.org/wiki/Main_Page";

    private static final By HEADING = By.id("firstHeading");
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_INPUT_FALLBACK = By.cssSelector("input[name='search']");

    public WikipediaEnMainPage(WebDriver driver) {
        super(driver);
    }

    public WikipediaEnMainPage open() {
        driver.get(URL);
        return waitUntilLoaded();
    }

    public WikipediaEnMainPage waitUntilLoaded() {
        visible(HEADING);
        return this;
    }

    public WikipediaArticlePage searchAndOpen(String query) {
        try {
            type(SEARCH_INPUT, query);
            pressEnter(SEARCH_INPUT);
        } catch (Exception e) {
            type(SEARCH_INPUT_FALLBACK, query);
            pressEnter(SEARCH_INPUT_FALLBACK);
        }
        return new WikipediaArticlePage(driver).waitUntilLoaded();
    }
}
