package pageobjects;

import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//h2[normalize-space()='My Account']")
    WebElement MyAccountTxt;
    @FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
    WebElement Logoutlnk;

    public boolean isMyaccountVisible(){
        try {
          return (MyAccountTxt.isDisplayed());
        }
        catch (Exception e){
        System.out.println( e.getMessage());
        return false;
        }
    }
    public  void clickLogoutBtn(){
        Logoutlnk.click();
    }
}
