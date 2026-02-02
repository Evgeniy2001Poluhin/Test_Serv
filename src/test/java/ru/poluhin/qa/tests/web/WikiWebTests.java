package ru.poluhin.qa.tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.poluhin.qa.pages.WikiWebPage;
import ru.poluhin.qa.utils.DriverFactory;

public class WikiWebTests {

    private WebDriver driver;
    private WikiWebPage wikiPage;
    private static final String BASE_URL = "https://ru.wikipedia.org/";

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createWebDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        wikiPage = new WikiWebPage(driver);
    }

    @Test
    public void testMainPageLoadAndElementsDisplay() {
        Assert.assertTrue(wikiPage.isMainPageContentDisplayed(), "Main Wikipedia page content is not displayed.");
    }

    @Test
    public void testSearchFunctionality() {
        String searchQuery = "Россия";
        String expectedArticleTitle = "Россия";

        wikiPage.searchFor(searchQuery);

        String heading = wikiPage.getFirstHeadingText();

        Assert.assertEquals(heading, expectedArticleTitle, "Search failed. Expected heading: '" + expectedArticleTitle + "', but got: " + heading);
    }

    @Test
    public void testRandomPageNavigation() {
        wikiPage.isMainPageContentDisplayed();
        String originalUrl = driver.getCurrentUrl();

        wikiPage.clickRandomPageLink();

        Assert.assertNotEquals(driver.getCurrentUrl(), originalUrl, "Transition to a random page did not occur (URL did not change).");
    }

    @Test
    public void testSearchInputInteractivity() {
        wikiPage.isMainPageContentDisplayed();

        Assert.assertTrue(wikiPage.isSearchInputDisplayedAndEnabled(), "Search input element is not displayed or enabled for interaction.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

