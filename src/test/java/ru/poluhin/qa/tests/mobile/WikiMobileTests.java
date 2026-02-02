package ru.poluhin.qa.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.poluhin.qa.pages.WikiMobilePage;
import ru.poluhin.qa.utils.DriverFactory;

import java.net.MalformedURLException;

public class WikiMobileTests {
    private AndroidDriver driver;
    private WikiMobilePage wikiMobilePage;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        driver = DriverFactory.createMobileDriver();
        wikiMobilePage = new WikiMobilePage(driver);
    }

    @Test
    public void testSearchInMobileWiki() {
        wikiMobilePage.skipInitialSetup();
        wikiMobilePage.searchFor("Appium");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
