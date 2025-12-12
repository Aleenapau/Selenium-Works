package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Keralapptloginpagefactoryclass;

public class Keralapptloginpagefactorytest {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://keralaproperty.in/member/login/");
        driver.manage().window().maximize();
    }

    @Test
    public void login() {
        Keralapptloginpagefactoryclass obj=new  Keralapptloginpagefactoryclass(driver);
        obj.pagesetup("adgg@gmail.com", "sghtht123");
        obj.loginpage();
    }
}
