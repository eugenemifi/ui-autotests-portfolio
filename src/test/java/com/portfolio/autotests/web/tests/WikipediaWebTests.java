package com.portfolio.autotests.web.tests;

import com.portfolio.autotests.web.pages.WikipediaArticlePage;
import com.portfolio.autotests.web.pages.WikipediaEnMainPage;
import com.portfolio.autotests.web.pages.WikipediaHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaWebTests extends BaseWebTest {

    @Test(description = "Wikipedia.org opens and shows the search input")
    public void openWikipediaHome_shouldShowSearchInput() {
        WikipediaHomePage home = new WikipediaHomePage(driver).open();
        Assert.assertTrue(home.isSearchVisible(), "Search input should be visible on Wikipedia.org home page");
        Assert.assertTrue(home.title().toLowerCase().contains("wikipedia"), "Title should contain 'Wikipedia'");
    }

    @Test(description = "Switch language from Wikipedia.org to English Wikipedia")
    public void fromHome_openEnglish_shouldOpenEnWiki() {
        WikipediaHomePage home = new WikipediaHomePage(driver).open();
        WikipediaEnMainPage enMain = home.openEnglish();

        Assert.assertTrue(enMain.url().contains("en.wikipedia.org"), "Should navigate to en.wikipedia.org");
        Assert.assertTrue(enMain.title().toLowerCase().contains("wikipedia"), "Title should contain 'Wikipedia'");
    }

    @Test(description = "Search a known article and verify its heading")
    public void searchFromEnglishMain_shouldOpenCorrectArticleHeading() {
        WikipediaEnMainPage enMain = new WikipediaEnMainPage(driver).open();
        WikipediaArticlePage article = enMain.searchAndOpen("Selenium (software)");

        Assert.assertEquals(article.headingText(), "Selenium (software)");
    }

    @Test(description = "Open article and navigate to 'History' section via table of contents")
    public void tocNavigation_shouldOpenHistorySection() {
        WikipediaArticlePage article = new WikipediaArticlePage(driver).openSeleniumSoftwareArticle();
        article.clickTocSection("History");

        Assert.assertTrue(article.isSectionPresent("History"), "History section anchor should be present");
    }
}
