package pages;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "address_delivery")
    private WebElement deliveryAddressBox;

    @FindBy(name = "message")
    private WebElement orderCommentTextArea;

    @FindBy(xpath = "//a[contains(text(),'Place Order')]")
    private WebElement placeOrderBtn;

    @FindBy(name = "name_on_card")
    private WebElement nameOnCardInput;

    @FindBy(name = "card_number")
    private WebElement cardNumberInput;

    @FindBy(name = "cvc")
    private WebElement cvcInput;

    @FindBy(name = "expiry_month")
    private WebElement expiryMonthInput;

    @FindBy(name = "expiry_year")
    private WebElement expiryYearInput;

    @FindBy(id = "submit")
    private WebElement payAndConfirmBtn;

    @FindBy(xpath = "//b[text()='Order Placed!']")
    private WebElement orderPlacedBanner;

    public boolean isDeliveryAddressDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(deliveryAddressBox)).isDisplayed();
    }

    public void enterCommentAndPlaceOrder(String comment) {
        orderCommentTextArea.sendKeys(comment);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", placeOrderBtn);
        placeOrderBtn.click();
    }

    public void enterCardDetailsAndPay(String name, String cardNum, String cvc, String month, String year) {
        wait.until(ExpectedConditions.visibilityOf(nameOnCardInput)).sendKeys(name);
        cardNumberInput.sendKeys(cardNum);
        cvcInput.sendKeys(cvc);
        expiryMonthInput.sendKeys(month);
        expiryYearInput.sendKeys(year);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", payAndConfirmBtn);
        payAndConfirmBtn.click();
    }

    public String getOrderConfirmationText() {
        return wait.until(ExpectedConditions.visibilityOf(orderPlacedBanner)).getText();
    }
}
