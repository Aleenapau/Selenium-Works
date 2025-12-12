package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Ebayimplicit 
{

    ChromeDriver driver;

    @BeforeTest
    public void setUp() 
    {
        driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
    }
    @Test
    public void login() 
    {
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    Actions act = new Actions(driver);
    WebElement electronics = driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/a"));
    act.moveToElement(electronics).perform();
    driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a")).click();
   
    }
}
