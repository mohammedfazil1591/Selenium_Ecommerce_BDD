
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final String baseUrl = "https://www.amazon.in/";
    private final By amazonLogo = By.xpath("//a[@aria-label='Amazon.in']");
    private final By searchBox = By.id("twotabsearchtextbox");
    private final By searchButton = By.id("nav-search-submit-button");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(baseUrl);
    }

    public void waitForLogo() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(amazonLogo));
    }

    public void search(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(searchBox)).clear();
        driver.findElement(searchBox).sendKeys(query);
        driver.findElement(searchButton).click();
    }
}