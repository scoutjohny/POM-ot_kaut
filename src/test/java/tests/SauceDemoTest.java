package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.LoginPage;

public class SauceDemoTest extends BaseTest{

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(String browser) throws Exception {
        init(browser);
    }

    @AfterMethod
    @Parameters({"quit"})
    public void tearDown(String quit) {
        if(quit.equalsIgnoreCase("Yes")){
            quit();
        }
    }

    @Test
    @Parameters({"env"})
    public void successfulLogin(String env) throws Exception {
        openApp(env);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.checkTitle("Swag Labs");  //1
        loginPage.fillTheField(loginPage.getUserName(),"standard_user");  //2
        loginPage.fillTheField(loginPage.getPassword(),"secret_sauce");   //3
        loginPage.clickLoginButton();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
}
