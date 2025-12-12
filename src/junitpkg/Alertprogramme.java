package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertprogramme {

    ChromeDriver driver;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("file:///C:/Users/HP/Downloads/Alert.html");

    }

    @Test
    public void alertmthd() {
        // Click the button to open the alert
        driver.findElement(By.xpath("/html/body/input[1]")).click();

        // Switch to alert box
        Alert alrt = driver.switchTo().alert();

        // Get alert text
        String text = alrt.getText();
        System.out.println("alert text = " + text);

        // Accept the alert (click OK)
        alrt.accept();
        // Use a.dismiss() instead if you want to click Cancel

        // Fill form fields after alert handling
        driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
        driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc");
        driver.findElement(By.xpath("/html/body/input[4]")).click();
    }
}
