package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Keralapptloginpagefactoryclass {

    WebDriver driver;
    WebDriverWait wait;

    // Locate elements
    @FindBy(id = "ulogin")
    WebElement pptusername;

    @FindBy(id = "upass")
    WebElement pptpassword;

    @FindBy(id = "sub_logbtn")
    WebElement pptlogin;

    // Constructor
    public Keralapptloginpagefactoryclass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Set username and password safely
    public void pagesetup(String username, String password) {
        wait.until(ExpectedConditions.visibilityOf(pptusername));
        pptusername.clear();
        pptusername.sendKeys(username.trim());

        wait.until(ExpectedConditions.visibilityOf(pptpassword));
        pptpassword.clear();
        pptpassword.sendKeys(password.trim());
    }

    // Click login button safely
    public void loginpage() {
        wait.until(ExpectedConditions.elementToBeClickable(pptlogin));
        pptlogin.click();
    }
}
