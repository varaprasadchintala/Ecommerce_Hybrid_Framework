package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".cart_description h4 a")
    private WebElement cartProductTitle;

    @FindBy(css = ".cart_total_price")
    private WebElement cartTotalPrice;

    @FindBy(xpath = "//a[contains(text(),'Proceed To Checkout')]")
    private WebElement proceedToCheckoutBtn;

    public void clearCartIfNotEmpty() {
        driver.get("https://automationexercise.com" + "/view_cart");
        List<WebElement> deleteButtons = driver.findElements(By.cssSelector(".cart_quantity_delete"));
        for (WebElement btn : deleteButtons) {
            btn.click();
        }
    }

    public String getCartProductName() {
        return cartProductTitle.getText();
    }

    public String getTotalPrice() {
        return cartTotalPrice.getText();
    }

    public void clickProceedToCheckout() {
        proceedToCheckoutBtn.click();
    }
}
