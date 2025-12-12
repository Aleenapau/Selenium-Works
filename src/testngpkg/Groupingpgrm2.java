package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groupingpgrm2 {

    
	ChromeDriver driver;

    @BeforeTest(alwaysRun=true)
    public void setup() {
    	System.out.println("@BeforeTest");
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
    }

    @Test(priority = 1, groups = "verify")
    public void urlvaldn() {
    	System.out.println("urlvalidationmthd");
        String url = driver.getCurrentUrl();
        System.out.println(url);
    }

    @Test(priority = 2, groups = "validtn")
    public void titlevaldn() {
    	System.out.println("titlevalidationmthd");
        String title = driver.getTitle();
        System.out.println(title);
    }

    @Test(priority = 3, groups = {"logingrp", "verify"})
    public void login() {
    	System.out.println("logingrpmthd");
        WebElement username = driver.findElement(By.id("email"));
        username.sendKeys("abc");

        WebElement pass = driver.findElement(By.id("pass"));
        pass.sendKeys("123");

        WebElement lgn = driver.findElement(By.name("login"));
        lgn.click();
    }
    @AfterTest(alwaysRun=true)
    public void teardown() {
    	driver.quit();
    }
    
}
