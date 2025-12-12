package testngpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker 
{
    WebDriver driver;

    @BeforeTest
    public void setup()
    {
        driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Datepicker.html");
        driver.manage().window().maximize();
    }

    @Test
    public void datepicker() throws Exception
    {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        
        driver.findElement(By.xpath("//*[@id='datepicker1']")).click();

        datepickermethod("August 2026", "23");
    }

    private void datepickermethod(String expmonth, String expdate)
    {
      
        while (true)
        {
            String month = driver.findElement(
                    By.xpath("//*[@id='ui-datepicker-div']/div/div"))
                    .getText();

            System.out.println("month= " + month);

            if (month.equals(expmonth))
            {
                break;   
            }
            else
            {
                
                driver.findElement(
                        By.xpath("//*[@id='ui-datepicker-div']/div/a[2]"))
                        .click();
            }
        }

       
        List<WebElement> date = driver.findElements(
                By.xpath("//*[@id='ui-datepicker-div']/table/tbody/tr/td/a"));

        for (WebElement d : date)
        {
            String datetext = d.getText();

            if (datetext.equals(expdate))
            {
                d.click();
                System.out.println("Date selected");
                break;
            }
        }
    }
}
