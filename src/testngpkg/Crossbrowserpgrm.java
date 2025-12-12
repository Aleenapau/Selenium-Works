package testngpkg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowserpgrm {

    WebDriver driver; 

    @Parameters("browser")
    @BeforeTest
    public void setup(String browser) 
    {
        if (browser.equalsIgnoreCase("chrome")) 
        {
            driver = new ChromeDriver();
            System.out.println("Chrome browser loaded successfully");
        } 
        else if (browser.equalsIgnoreCase("firefox")) 
        {
            driver = new FirefoxDriver();
            System.out.println("Firefox browser loaded successfully");
        } 
        else 
        {
            driver = new InternetExplorerDriver();
            System.out.println("Internet Explorer browser loaded successfully");
        }
    }

    @Test
    public void dis() throws Exception {
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        // Thread.sleep(2000);
    }
    
    @AfterTest
    public void teardown() {
        driver.quit();
    }

}
