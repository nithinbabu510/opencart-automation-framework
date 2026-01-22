package pageobjects;

import com.sun.source.tree.TryTree;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import javax.xml.xpath.XPath;

public class AccountRegistrationPage extends BasePage{
    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstname;
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastname;
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;
    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement txtPhoneNumber;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPassword;
    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement txtConfirmPass;
    @FindBy(xpath = "//label[normalize-space()='Yes']")
    WebElement rdoSubscribeYes;
    @FindBy(xpath = "//input[@value='0']")
    WebElement rdoSubscribeNo;
    @FindBy(xpath = "//input[@name='agree']")
    WebElement ChdPrivacyPolicy;
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;
    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;

    public void setFirstname(String fname){
        txtFirstname.sendKeys(fname);
    }
    public void setLastname(String lname){
        txtLastname.sendKeys(lname);
    }
    public void setEmail(String email){
        txtEmail.sendKeys(email);
    }
    public void setphoneNumber(String phoneNum){
        txtPhoneNumber.sendKeys(phoneNum);
    }
    public void setpassword(String password){
        txtPassword.sendKeys(password);
    }
    public void setConfirmpassword(String ConfPassword){
        txtConfirmPass.sendKeys(ConfPassword);
    }
    public void setPrivacypolicy(){
        ChdPrivacyPolicy.click();
    }
    public void setContinuebutton(){
        btnContinue.click();
    }
    public String getConfirmationMessage(){
        try {
         return(msgConfirmation.getText());
        }catch (Exception e){
            return(e.getMessage());
        }
    }
}
