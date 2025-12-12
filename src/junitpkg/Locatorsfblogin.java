package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorsfblogin {

    ChromeDriver driver; // Declare driver

    @Before
    public void setup() {
        driver = new ChromeDriver(); // Initialize ChromeDriver
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void login() {
        // Enter email
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("abc@gmail.com");

        // ✅ Correct password element and variable
        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("abc123");

        // Click on login button
        WebElement loginbtn = driver.findElement(By.name("login"));
        loginbtn.click();
    }

    @After
    public void tearDown() {
        driver.quit(); // Close browser after test
    }
}
