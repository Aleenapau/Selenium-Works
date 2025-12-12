package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pomclass.Fbloginfact2;



public class Fbtestfact2 {
	WebDriver driver;

	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
	}
	
	@Test
	public void testlogin()
	{
		Fbloginfact2 ob=new Fbloginfact2(driver);	
		ob.setvalues("abc@gmail.com", "adadc");
		ob.login();
	}

}