package pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
    WebDriver driver;
    WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "search_product")
    private WebElement searchBox;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(xpath = "(//a[contains(@class,'add-to-cart')])[1]")
    private WebElement firstAddToCartBtn;

    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartModalLink;

    public void searchAndAddProduct(String productName) {
        driver.get("https://automationexercise.com" + "/products");
        if (driver.getTitle().contains("Just a moment") || driver.getPageSource().contains("cf-browser-verification")) {
            throw new org.testng.SkipException("Cloudflare blocked Azure CI runner IP on /products");
        }
        wait.until(ExpectedConditions.visibilityOf(searchBox)).sendKeys(productName);
        searchButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewCartModalLink)).click();
    }


}
