package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandler2 {

    WebDriver driver;

    @BeforeTest
    public void setup()
    {
        driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Windows.html");
        driver.manage().window().maximize();
    }

    @Test
    public void testwindow() throws Exception
    {
       
        String parentwindow = driver.getWindowHandle();
        System.out.println("title = " + driver.getTitle());

       
        WebElement tabbtn = driver.findElement(By.xpath("//*[@id=\"Tabbed\"]/a/button"));
        tabbtn.click();
        System.out.println("title = " + driver.getTitle());
        Thread.sleep(2000);

        driver.switchTo().window(parentwindow);

        
        WebElement windowbtn = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
        windowbtn.click();
        driver.findElement(By.xpath("//*[@id=\"Seperate\"]/button")).click();
        System.out.println("title = " + driver.getTitle());
        Thread.sleep(2000);

        driver.switchTo().window(parentwindow);

       
        WebElement multiple = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a"));
        multiple.click();
        driver.findElement(By.xpath("//*[@id=\"Multiple\"]/button")).click();
        System.out.println("title = " + driver.getTitle());
        Thread.sleep(2000);
    }
}
