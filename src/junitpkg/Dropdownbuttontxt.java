package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownbuttontxt {
    ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        driver.manage().window().maximize();
    }

    @Test
    public void dropdownAndButtonText() {
        // Select Day
        WebElement day = driver.findElement(By.xpath("//select[contains(@name, 'DOB_Day')]"));
        Select selectDay = new Select(day);
        selectDay.selectByValue("02");

        // Select Month
        WebElement month = driver.findElement(By.xpath("//select[contains(@name, 'DOB_Month')]"));
        Select selectMonth = new Select(month);
        selectMonth.selectByVisibleText("FEB");

        // Select Year
        WebElement year = driver.findElement(By.xpath("//select[contains(@name, 'DOB_Year')]"));
        Select selectYear = new Select(year);
        selectYear.selectByValue("2000");

        // Locate the "Check availability" button
        WebElement btn = driver.findElement(By.xpath("//input[@value='Check availability']"));

        // Get button text using getAttribute("value")
        String buttonText = btn.getAttribute("value");

        // Validate button text
        if (buttonText.equals("Check availability")) {
            System.out.println("Pass — Button text is correct: " + buttonText);
        } else {
            System.out.println("Fail — Button text is incorrect: " + buttonText);
        }

        // Close the browser
        driver.quit();
    }
}
