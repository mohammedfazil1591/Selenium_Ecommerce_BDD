package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.HomePage;
import pages.ProductPage;
import pages.ResultsPage;

public class SearchSteps {

    private final WebDriver driver = Hooks.driver;
    private HomePage homePage;
    private ResultsPage resultsPage;
    private ProductPage productPage;

    private String listingName;   // captured from results page

    @Given("I am on the Amazon home page")
    public void i_am_on_the_amazon_home_page() {
        homePage = new HomePage(driver);
        homePage.open();
        homePage.waitForLogo();
    }

    @When("I search for {string}")
    public void i_search_for(String query) {
        homePage.search(query);
        resultsPage = new ResultsPage(driver);
        resultsPage.waitForResultsToLoad();
    }

    @When("I filter results by brand {string}")
    public void i_filter_results_by_brand(String brand) {
        resultsPage.selectBrand(brand);
        resultsPage.waitForResultsToLoad(); // wait again after filter
    }

    @When("I open the first product in the results")
    public void i_open_the_first_product_in_the_results() {
        listingName = resultsPage.getFirstListingName();
        productPage = resultsPage.openFirstListingInNewTab();
    }

    @Then("the product title should contain the listing name")
    public void the_product_title_should_contain_the_listing_name() {
        String productTitle = productPage.getProductTitle();
        System.out.println("Listing: " + listingName);
        System.out.println("Detail Page Title: " + productTitle);
        Assert.assertTrue(productTitle.contains(listingName),
                "Expected product title to contain listing name.\nListing: "
                        + listingName + "\nTitle: " + productTitle);
    }
}