package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoisdisplayed {

    WebDriver driver;

    @Before
    public void setup() {
        // If ChromeDriver not in PATH, uncomment and set path:
        // System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        driver.manage().window().maximize();
    }

    @Test
    public void logomethod() {
        WebElement logo = driver.findElement(By.xpath("//img[@title='Rediffmail']"));
        boolean a = logo.isDisplayed();
        System.out.println("Logo is displayed: " + a);
    }

    @Test
    public void radiobtn() {
        WebElement radio = driver.findElement(By.xpath("//input[@value='f']"));
        radio.click();
        boolean b = radio.isSelected();
        System.out.println("Radio button is selected: " + b);
    }

    @Test
    public void checkboxmthd() {
        WebElement checkbox = driver.findElement(By.xpath("//input[@class='nomargin']"));
        checkbox.click();
        boolean c = checkbox.isSelected();
        System.out.println("Checkbox is selected: " + c);
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
