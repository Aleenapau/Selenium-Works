package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copypaste {

    ChromeDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        driver.manage().window().maximize();
    }

    @Test
    public void login() {
        WebElement fullname = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input[1]"));
        fullname.sendKeys("Abcd");

        WebElement mail = driver.findElement(By.xpath("//input[contains(@id,'login')]"));

        Actions act = new Actions(driver);
        act.keyDown(fullname, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL); // ctrl+a
        act.keyDown(fullname, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL); // ctrl+c
        act.keyDown(mail, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);     // ctrl+v

        act.perform(); // executes all actions
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
