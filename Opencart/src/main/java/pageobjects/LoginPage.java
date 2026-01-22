package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement Username;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement Password;
    @FindBy(xpath = "//input[@value='Login']")
    WebElement LoginButton;

    public void setEmail(String email)
    {
        Username.sendKeys(email);
    }
    public void setPassword(String pass){
        Password.sendKeys(pass);
    }
    public void ClickLoginbutton()
    {
      LoginButton.click();
    }
}
