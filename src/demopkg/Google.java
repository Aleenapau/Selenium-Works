package demopkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");

        String expected_title = "Google";
        String actual_title = driver.getTitle(); 

        if (expected_title.equals(actual_title)) {  
        	System.out.println("Successful");
        } else {
            System.out.println("Unsuccessful");
        }
    }
}
