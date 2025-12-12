package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandler {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
    }

    @Test
    public void testWindowHandling() throws Exception {
        // Store parent window
        String parentWindow = driver.getWindowHandle();
        System.out.println("Google Title: " + driver.getTitle());

        // Open Facebook in new tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.facebook.com");
        System.out.println("Facebook Title: " + driver.getTitle());

        // Open eBay in new tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.ebay.com");
        System.out.println("eBay Title: " + driver.getTitle());

        // Store all window handles
        ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());

        // Switch to second tab (Facebook)
        driver.switchTo().window(windows.get(1));
        System.out.println("Current Tab Title (2nd): " + driver.getTitle());

        Thread.sleep(2000);

        // Switch back to parent (Google)
        driver.switchTo().window(parentWindow);
        System.out.println("Back to Parent Window: " + driver.getTitle());
    }
}
