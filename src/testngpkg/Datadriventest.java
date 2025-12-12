package testngpkg;

import java.io.IOException;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriventest {

    ChromeDriver driver;

    @BeforeTest
    public void setup() 
    {
       
        driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
    }

    @Test
    public void main() throws IOException, Exception {
        driver.findElement(By.xpath("//*[@id='username']")).sendKeys("student");
        driver.findElement(By.xpath("//*[@id='password']")).sendKeys("Password123");
        driver.findElement(By.xpath("//*[@id='submit']")).click();
        Thread.sleep(3000);

        String expurl = "https://practicetestautomation.com/logged-in-successfully/";
        String actualurl = driver.getCurrentUrl();
        //if (expurl.equals(actualurl)) {
             //System.out.println("login successful");
        // } else {
         //    System.out.println("login failed");
       // }
       // Optional alternative check
        System.out.println(actualurl);

        Assert.assertEquals(expurl, actualurl);
        System.out.println("Success");

       
    }
}
