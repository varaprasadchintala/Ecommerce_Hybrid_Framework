package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Parameters({"browser"})
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        initDriver(browser);
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        // Returns 2D Object array (can also connect to ExcelUtils.getTestData(...))
        return new Object[][] {
                {"wronguser1@test.com", "pass123"},
                {"wronguser2@test.com", "pass456"}
        };
    }

    // 1. priority (-1 executes before 0 and positive priorities)
    @Test(priority = -1)
    public void verifyHomePageTitle() {
        String title = getDriver().getTitle();
       Assert.assertTrue(title.contains("Automation Exercise"), "Title mismatch!");
     //testing purpose to check field test.xml
       // Assert.assertTrue(title.contains("Wrong Title 999"), "Intentional Failure to test Retry & Report!");

    }

    // 2. DataProvider returning 2D Object[][]
    @Test(priority = 1, dataProvider = "loginData")
    public void verifyInvalidLoginWithDataProvider(String email, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginToApp(email, password);
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be visible!");
    }

    // 3. invocationCount (runs the same test multiple times)
    @Test(priority = 2, invocationCount = 2)
    public void verifyPortalLoadsConsistently() {
        Assert.assertNotNull(getDriver().getCurrentUrl());
    }

    @AfterMethod
    public void tearDown() {
        quitDriver();
    }
}
