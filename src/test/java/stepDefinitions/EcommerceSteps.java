package stepDefinitions;

import api.ProductApiClient;
import base.BaseClass;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class EcommerceSteps {

    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;
    ProductApiClient apiClient = new ProductApiClient();
    String apiReturnedProduct;

//    @Given("the user launches the e-commerce application")
//    public void the_user_launches_the_ecommerce_application() {
//        if (BaseClass.getDriver() != null) {
//            Assert.assertTrue(BaseClass.getDriver().getTitle().contains("Automation Exercise"));
//        }
//    }
@Given("the user launches the e-commerce application")
public void the_user_launches_the_ecommerce_application() {
    if (BaseClass.getDriver() != null) {
        new org.openqa.selenium.support.ui.WebDriverWait(BaseClass.getDriver(), java.time.Duration.ofSeconds(15))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.titleContains("Automation Exercise"));
        Assert.assertTrue(BaseClass.getDriver().getTitle().contains("Automation Exercise"));
    }
}

    @When("the user logs in with valid credentials from config")
    public void the_user_logs_in_with_valid_credentials_from_config() {
        loginPage = new LoginPage(BaseClass.getDriver());
        loginPage.loginToApp(
                BaseClass.prop.getProperty("userEmail"),
                BaseClass.prop.getProperty("userPassword")
        );
    }

    @When("the user searches and adds {string} to the cart")
    public void the_user_searches_and_adds_to_the_cart(String productName) {
        productsPage = new ProductsPage(BaseClass.getDriver());
        productsPage.searchAndAddProduct(productName);
    }

    @Then("the product {string} with price {string} should be visible in the cart")
    public void the_product_with_price_should_be_visible_in_the_cart(String expectedProduct, String expectedPrice) {
        cartPage = new CartPage(BaseClass.getDriver());
        Assert.assertEquals(cartPage.getCartProductName(), expectedProduct);
        Assert.assertEquals(cartPage.getTotalPrice(), expectedPrice);
    }

    @When("the user proceeds to checkout and completes card payment")
    public void the_user_proceeds_to_checkout_and_completes_card_payment() {
        cartPage.clickProceedToCheckout();
        checkoutPage = new CheckoutPage(BaseClass.getDriver());
        Assert.assertTrue(checkoutPage.isDeliveryAddressDisplayed(), "Delivery address box missing!");
        checkoutPage.enterCommentAndPlaceOrder("Deliver between 10 AM and 6 PM");
        checkoutPage.enterCardDetailsAndPay("Vara Prasad", "4111111111111111", "123", "12", "2028");
    }

    @Then("the order confirmation message {string} should be displayed")
    public void the_order_confirmation_message_should_be_displayed(String expectedBanner) {
        Assert.assertEquals(checkoutPage.getOrderConfirmationText(), expectedBanner);
    }

    @When("the user searches for {string} using the Products API")
    public void the_user_searches_for_using_the_products_api(String productName) throws Exception {
        apiReturnedProduct = apiClient.searchProductViaApi(productName);
    }

    @Then("the API response should return matching product {string}")
    public void the_api_response_should_return_matching_product(String expectedProduct) {
        Assert.assertEquals(apiReturnedProduct, expectedProduct);
    }
}

//package stepDefinitions;
//
//import api.ProductApiClient;
//import base.BaseClass;
//import io.cucumber.java.en.*;
//import org.testng.Assert;
//import pages.CartPage;
//import pages.ProductsPage;
//
//public class EcommerceSteps {
//
//    ProductsPage productsPage;
//    CartPage cartPage;
//    ProductApiClient apiClient = new ProductApiClient();
//    String apiReturnedProduct;
//
//    @Given("the user launches the e-commerce application")
//    public void the_user_launches_the_ecommerce_application() {
//        if (BaseClass.getDriver() != null) {
//            Assert.assertTrue(BaseClass.getDriver().getTitle().contains("Automation Exercise"));
//        }
//    }
//
//    @When("the user searches and adds {string} to the cart")
//    public void the_user_searches_and_adds_to_the_cart(String productName) {
//        productsPage = new ProductsPage(BaseClass.getDriver());
//        productsPage.searchAndAddProduct(productName);
//    }
//
//    @Then("the product {string} should be visible in the cart")
//    public void the_product_should_be_visible_in_the_cart(String expectedProduct) {
//        cartPage = new CartPage(BaseClass.getDriver());
//        Assert.assertEquals(cartPage.getCartProductName(), expectedProduct);
//    }
//
//    @When("the user searches for {string} using the Products API")
//    public void the_user_searches_for_using_the_products_api(String productName) throws Exception {
//        apiReturnedProduct = apiClient.searchProductViaApi(productName);
//    }
//
//    @Then("the API response should return matching product {string}")
//    public void the_api_response_should_return_matching_product(String expectedProduct) {
//        Assert.assertEquals(apiReturnedProduct, expectedProduct);
//    }
//}
