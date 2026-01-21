package TestScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class ScriptsTestCase {
    WebDriver driver;

    @Test
    public void amazonListing(){
        driver= new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement amazonLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@aria-label='Amazon.in']")));
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("laptop");
        WebElement searchButton = driver.findElement(By.id("nav-search-submit-button"));
        searchButton.click();

        String brand = "Apple"; // example
        WebElement brandSelect = driver.findElement(
                By.xpath("//div[@id='brandsRefinements']//span[text()='" + brand + "']/preceding-sibling::div")
        );

        brandSelect.click();

        WebElement productLink= driver.findElement(By.xpath("(//div[@data-cy=\"title-recipe\"])[1]"));
        WebElement spanInsideLink = driver.findElement(By.xpath("(//div[@data-cy=\"title-recipe\"]//a//h2//span)[1]"));
        String productName = spanInsideLink.getText();
        System.out.println("Listing Product Name: " + productName);

        String originalWindow = driver.getWindowHandle();
        Set<String> oldWindows = driver.getWindowHandles();
        productLink.click();


        wait.until(driver -> driver.getWindowHandles().size() > oldWindows.size());
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        WebElement productTitle = driver.findElement(By.id("titleSection"));
        String actualTitle = productTitle.getText();
        System.out.println(actualTitle);
        Assert.assertTrue(actualTitle.contains(productName), "Product title should contain listing name");


        driver.quit();

    }
}
