package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Fbclasslogin;

public class Fblogintest 
{

    WebDriver driver;

    @BeforeTest
    public void setup() 
    {
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
        driver.manage().window().maximize();
    }

    @Test
    public void testlogin() 
    {

       
        Fbclasslogin ob = new Fbclasslogin(driver);
        ob.setvalues("bv@gmail.com", "adadc");
        ob.login();
    }
}
