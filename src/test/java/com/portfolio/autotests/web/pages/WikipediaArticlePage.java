package com.portfolio.autotests.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WikipediaArticlePage extends BaseWebPage {

    private static final By ARTICLE_HEADING = By.id("firstHeading");

    // Default TOC on MediaWiki pages, and a possible Vector 2022 TOC
    private static final String TOC_LINK_CSS = "#toc a[href='#%s'], nav#vector-toc a[href='#%s']";

    public WikipediaArticlePage(WebDriver driver) {
        super(driver);
    }

    public WikipediaArticlePage waitUntilLoaded() {
        visible(ARTICLE_HEADING);
        return this;
    }

    public String headingText() {
        return visible(ARTICLE_HEADING).getText();
    }

    public WikipediaArticlePage open(String articlePathOrUrl) {
        if (articlePathOrUrl.startsWith("http")) {
            driver.get(articlePathOrUrl);
        } else {
            driver.get("https://en.wikipedia.org/wiki/" + articlePathOrUrl);
        }
        return waitUntilLoaded();
    }

    public WikipediaArticlePage openSeleniumSoftwareArticle() {
        driver.get("https://en.wikipedia.org/wiki/Selenium_(software)");
        return waitUntilLoaded();
    }

    public WikipediaArticlePage clickTocSection(String anchorId) {
        By tocLink = By.cssSelector(String.format(TOC_LINK_CSS, anchorId, anchorId));
        try {
            click(tocLink);
        } catch (Exception e) {
            // Fallback: click by visible text (works if TOC structure changed)
            click(By.linkText(anchorId));
        }

        // verify the section exists (anchor on the page)
        visible(By.id(anchorId));
        return this;
    }

    public boolean isSectionPresent(String anchorId) {
        return visible(By.id(anchorId)).isDisplayed();
    }
}
