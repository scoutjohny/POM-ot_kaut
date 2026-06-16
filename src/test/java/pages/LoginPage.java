package pages;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage extends BasePage{
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".login_logo")
    WebElement loginPageTitle;

    @FindBy(css = "#user-name")
    WebElement userName;

    @FindBy(css = "#password")
    WebElement password;

    @FindBy(xpath = "//*[@id='login-button']")
    WebElement loginButton;

    public void checkTitle(String expectedTitle) {
        Assert.assertEquals(loginPageTitle.getText(),expectedTitle);
    }

    public WebElement getUserName() {
        return userName;
    }

    public WebElement getPassword() {
        return password;
    }

//    public void fillUserName(String username) {
//        userName.sendKeys(username);
//    }
//
//    public void fillPassword(String pass){
//        password.sendKeys(pass);
//    }

    public void fillTheField(@NonNull WebElement element, String text) {
        element.sendKeys(text);
    }

    public void clickLoginButton() {
        loginButton.click();
    }
}
