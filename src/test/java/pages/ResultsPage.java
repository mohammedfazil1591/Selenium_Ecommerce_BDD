package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class ResultsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Result card and product title locators (aligned with your script)
    private final By firstCard = By.xpath("(//div[@data-cy='title-recipe'])[1]");
    private final By firstCardTitleSpan = By.xpath("(//div[@data-cy='title-recipe']//a//h2//span)[1]");

    // A generic "results loaded" heuristic (wait for at least one result card)
    private final By anyResultCard = By.xpath("//div[@data-cy='title-recipe']");

    public ResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitForResultsToLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(anyResultCard));
    }

    public void selectBrand(String brand) {
        // Your working XPath for brand checkbox
        By brandCheckbox = By.xpath("//div[@id='brandsRefinements']//span[text()='" + brand + "']/preceding-sibling::div");

        // Occasionally Amazon puts the clickable area on the label/anchor
        try {
            WebElement el = wait.until(ExpectedConditions.elementToBeClickable(brandCheckbox));
            el.click();
        } catch (ElementClickInterceptedException e) {
            // Fallback: click parent link/label containing the span text
            By brandLabel = By.xpath("//div[@id='brandsRefinements']//span[normalize-space(text())='" + brand + "']/ancestor::*[self::a or self::label][1]");
            wait.until(ExpectedConditions.elementToBeClickable(brandLabel)).click();
        }
    }

    public String getFirstListingName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstCardTitleSpan));
        return driver.findElement(firstCardTitleSpan).getText().trim();
    }

    public ProductPage openFirstListingInNewTab() {
        String originalWindow = driver.getWindowHandle();
        Set<String> oldWindows = driver.getWindowHandles();

        wait.until(ExpectedConditions.elementToBeClickable(firstCard));
        driver.findElement(firstCard).click();

        // Wait for new window/tab
        wait.until(d -> d.getWindowHandles().size() > oldWindows.size());

        // Switch to new window
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        return new ProductPage(driver);
    }
}