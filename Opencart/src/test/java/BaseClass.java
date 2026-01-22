import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;  //log4j
import org.apache.logging.log4j.Logger;     //log4j
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public WebDriver driver;
    public Logger logger;//for log4j
    public Properties p;
    @BeforeClass
    @Parameters("browser")
    public void setup(String br) throws IOException {
        FileReader file = new FileReader("C:\\Users\\nithi\\IdeaProjects\\Opencart\\src\\main\\resources\\config.properties");
        logger= (Logger) LogManager.getLogger(this.getClass());
        p=new Properties();
        p.load(file);
        if (br.equalsIgnoreCase("chrome"))
        {
            driver = new ChromeDriver();
        } else if (br.equalsIgnoreCase("edge"))
        {
            driver =  new EdgeDriver();
        } else if (br.equalsIgnoreCase("firefox"))
        {
            driver = new FirefoxDriver();

        }else
        {
            throw new RuntimeException("invalid browser name"+br);

        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //driver.get("https://tutorialsninja.com/demo/index.php?route=account/account");
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }
    @AfterClass
    public void teardown(){
        driver.quit();
    }
    public String RandomString(){
        String generatedString= RandomStringUtils.randomAlphabetic(5);
        return generatedString;
    }
    public String RandomNumber(){
        String generatedNumber = RandomStringUtils.randomNumeric(10);
        return generatedNumber;
    }
    public String RandomAlphaNumeric(){
        String generatedString = RandomStringUtils.randomAlphabetic(3);
        String generatedNumber = RandomStringUtils.randomNumeric(3);
        return (generatedString+"#"+generatedNumber);
    }
}
