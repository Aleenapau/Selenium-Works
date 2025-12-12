package junitpkg;

import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount {
    ChromeDriver driver;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void link() {
        // Find all links on the page
        List<WebElement> li = driver.findElements(By.tagName("a"));
        int linkcount = li.size();
        System.out.println("Total number of links: " + linkcount);

        // Check if link count is 30
        if (linkcount == 30) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

        // Print link URL and link text
        for (WebElement e : li) {
            String lin = e.getDomAttribute("href");
            String linktext = e.getText();
            System.out.println(lin + " --- " + linktext);
        }
    }

    @After
    public void teardown() {
        driver.quit();
    }
}

