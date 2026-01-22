import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.AccountRegistrationPage;
import pageobjects.HomePage;

public class TC01AccountRegistration extends BaseClass {


    @Test
    public void VerifyAccountRegistration(){
        logger.info("***** Starting TC01AccountRegistration ****");
       try {
           HomePage hp = new HomePage(driver);

           hp.clickMyAccount();
           logger.info("clicked on my account");

           hp.ClickRegistorButton();
           logger.info("clicked on Registor button");

           AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
           logger.info("providing customer details");
           regpage.setFirstname(RandomString().toUpperCase());
           regpage.setLastname(RandomString().toUpperCase());
           regpage.setEmail(RandomString() + "@gmail.com");
           regpage.setphoneNumber(RandomNumber());

           String password = RandomAlphaNumeric();
           regpage.setpassword(password);
           regpage.setConfirmpassword(password);

           regpage.setPrivacypolicy();
           regpage.setContinuebutton();
           logger.info("validating expected message");

           String confmsg = regpage.getConfirmationMessage();
           if (confmsg.equals("Your Account Has Been Created!"))
           {
               Assert.assertTrue(true);
           }
           else
           {
               logger.error("Test failed..");
               logger.debug("Debug logs..");
               Assert.assertTrue(false);


           }
           //Assert.assertEquals(confmsg, "Your Account Has Been Created!");
           }
       catch (Exception e)
       {

           Assert.fail(e.getMessage());
       }
       logger.info("*** Finished TC001_AccountRegistration");

    }

}
