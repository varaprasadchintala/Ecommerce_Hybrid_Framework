package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // 1. @FindBy: Single locator condition
    @FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
    private WebElement signupLoginLink;

    // 2. @FindBys: AND condition (Both locators must match)
    @FindBys({
            @FindBy(tagName = "input"),
            @FindBy(xpath = "//input[@data-qa='login-email']")
    })
    private WebElement loginEmailInput;

    // 3. @FindAll: OR condition (Any one matching locator works)
    @FindAll({
            @FindBy(xpath = "//input[@data-qa='login-password']"),
            @FindBy(name = "password")
    })
    private WebElement loginPasswordInput;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[contains(text(),'Your email or password is incorrect!')]")
    private WebElement errorMessage;

    public void loginToApp(String email, String password) {
        signupLoginLink.click();
        loginEmailInput.sendKeys(email);
        loginPasswordInput.sendKeys(password);
        loginButton.click();
    }

    public boolean isErrorDisplayed() {
        return errorMessage.isDisplayed();
    }
}
