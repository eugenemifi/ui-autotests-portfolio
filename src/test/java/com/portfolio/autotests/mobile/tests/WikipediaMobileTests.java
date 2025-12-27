package com.portfolio.autotests.mobile.tests;

import com.portfolio.autotests.mobile.screens.ArticleScreen;
import com.portfolio.autotests.mobile.screens.MainScreen;
import com.portfolio.autotests.mobile.screens.OnboardingScreen;
import com.portfolio.autotests.mobile.screens.SearchScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaMobileTests extends BaseMobileTest {

    @Test(description = "Skip onboarding if present and verify main screen is loaded")
    public void shouldSkipOnboardingAndShowMainScreen() {
        new OnboardingScreen(driver).dismissIfPresent();

        MainScreen main = new MainScreen(driver).waitUntilLoaded();
        Assert.assertTrue(main.isSearchVisible(), "Search container should be visible on main screen");
    }

    @Test(description = "Search for a known article and verify the opened article title")
    public void shouldSearchAndOpenCorrectArticle() {
        new OnboardingScreen(driver).dismissIfPresent();

        MainScreen main = new MainScreen(driver).waitUntilLoaded();
        SearchScreen search = main.openSearch();

        search.search("Selenium (software)");

        ArticleScreen article;
        try {
            article = search.openResultByExactTitle("Selenium (software)");
        } catch (Exception e) {
            // If exact match locator is not found for a specific app version,
            // open the first result as a fallback to keep the test resilient.
            article = search.openFirstResult();
        }

        Assert.assertEquals(article.titleText(), "Selenium (software)");
    }

    @Test(description = "Search for a nonsense query and verify empty state is shown")
    public void shouldShowEmptyStateForNonsenseQuery() {
        new OnboardingScreen(driver).dismissIfPresent();

        MainScreen main = new MainScreen(driver).waitUntilLoaded();
        SearchScreen search = main.openSearch();

        search.search("asdasdasdasdasd_qwerty_123");

        search.waitForEmptyState();
        Assert.assertTrue(search.isEmptyStateVisible(), "Empty state should be displayed for nonsense query");
    }
}
