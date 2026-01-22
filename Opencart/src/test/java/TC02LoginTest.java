import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;

public class TC02LoginTest extends BaseClass{
@Test
    public void verifylogin(){
        logger.info("*****Strating TC02LoginTest");
       try {
           HomePage hp = new HomePage(driver);
           hp.clickMyAccount();
           hp.ClickLoginButton();

           LoginPage lp = new LoginPage(driver);
           lp.setEmail(p.getProperty("email"));
           lp.setPassword(p.getProperty("password"));
           lp.ClickLoginbutton();

           MyAccountPage mccp = new MyAccountPage(driver);
           boolean targetpage = mccp.isMyaccountVisible();
           Assert.assertEquals(targetpage, true, "Login failed");
       }
       catch (Exception e)
       {
           Assert.fail();
           String message =e.getMessage();
           System.out.println(message);
       }
    }
}
