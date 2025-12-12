package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Titleverificationfacebbook2 {

    ChromeDriver driver;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize(); // maximize browser window
    }

    @Test
    public void titleVerification() {
        String expected_title = "Facebook – log in or sign up";
        String actual_title = driver.getTitle();
        System.out.println("Actual Title: " + actual_title);

        if (expected_title.equals(actual_title)) {
            System.out.println("Title matching");
        } else {
            System.out.println("Title not matching");
        }
    }

    @After
    public void teardown() {
        // Only one close command is needed
        driver.quit(); // closes all browser windows and ends the session
    }
}
