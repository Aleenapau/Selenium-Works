package testngpkg;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven2 {

    ChromeDriver driver;

    @BeforeTest
    public void setup() 
    {   
        driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
    }

    @Test
    public void loginTest() throws IOException, Exception {

        // Username & Password (Correct data)
        driver.findElement(By.xpath("//*[@id='username']")).sendKeys("student");
        driver.findElement(By.xpath("//*[@id='password']")).sendKeys("Password123");

        // Click Login
        driver.findElement(By.xpath("//*[@id='submit']")).click();
        Thread.sleep(3000);

        // URL Validation
        String expurl = "https://practicetestautomation.com/logged-in-successfully/";
        String actualurl = driver.getCurrentUrl();

        if (expurl.equals(actualurl)) {
            System.out.println("Login Success");
        } else {
            System.out.println("Login Failed");
        }
    }
}
