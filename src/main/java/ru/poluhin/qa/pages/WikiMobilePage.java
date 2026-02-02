package ru.poluhin.qa.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WikiMobilePage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public WikiMobilePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void skipInitialSetup() {
        try {
            WebElement skip = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//*[contains(@text, 'SKIP') or contains(@resource-id, 'skip')]")
            ));
            skip.click();
            System.out.println("Кнопка Skip нажата.");
        } catch (Exception e) {
            System.out.println("Экран обучения не найден или уже пропущен.");
        }
    }

    public void searchFor(String query) {
        // Ищем строку поиска по ID, Accessibility ID или тексту
        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(
            AppiumBy.xpath("//*[@resource-id='org.wikipedia.alpha:id/search_container' or @content-desc='Search Wikipedia' or contains(@text, 'Search')]")
        ));
        searchField.click();
        System.out.println("Кликнули по полю поиска.");

        // Вводим текст
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
            AppiumBy.id("org.wikipedia.alpha:id/search_src_text")
        ));
        input.sendKeys(query);
        System.out.println("Текст введен.");
    }
}
