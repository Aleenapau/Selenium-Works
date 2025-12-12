package junitpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Titleverification3 {

    static String url = "https://www.google.com/";

    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver(); // to open Chrome browser
        driver.get(url);

        // to get the page source code
        String src = driver.getPageSource();

        // verify if the source contains the word "google"
        if (src.contains("google")) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        driver.quit(); // close the browser
    }
}
