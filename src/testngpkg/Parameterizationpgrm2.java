package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterizationpgrm2 {
ChromeDriver driver;
@BeforeTest
public void setup() {
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
}
@Parameters({"Username","Password"})
@Test
public void login(String Username,String Password) {
	System.out.println(Username);
	System.out.println(Password);
	
	WebElement email=driver.findElement(By.id("email"));
	email.sendKeys(Username);
	
	WebElement pass=driver.findElement(By.id("pass"));
	pass.sendKeys(Password);
	
	WebElement log=driver.findElement(By.name("login"));
	log.click();
	}
@AfterTest
public void teardown() {
	driver.quit();
}

}