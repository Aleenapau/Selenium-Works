package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathprogramme {
	ChromeDriver driver;
	
	
@Before
public void setup() {
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	}


@Test
public void login() {
	WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
    email.sendKeys("abc@gmail.com");

    WebElement pass = driver.findElement(By.xpath("//input[@id='pass']"));
    pass.sendKeys("abc123");

    WebElement loginbtn = driver.findElement(By.xpath("//button[@name='login']"));
    loginbtn.click();
}





}
