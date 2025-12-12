
package testngpkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven3 {

    WebDriver driver;

    @BeforeTest
    public void beforeTest() {
        // Initialize ChromeDriver
        driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
    }

    @Test
    public void loginTest() throws IOException, InterruptedException {
        // Load Excel file
        FileInputStream file = new FileInputStream("C:\\Users\\HP\\OneDrive\\Desktop\\SELENIUM WORKS\\login_details.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheet("login");
        int rowCount = sheet.getLastRowNum();

        for (int i = 1; i <= rowCount; i++) {
            String username = sheet.getRow(i).getCell(0).getStringCellValue();
            String password = sheet.getRow(i).getCell(1).getStringCellValue();

            System.out.println("Username: " + username);
            System.out.println("Password: " + password);

            // Refresh page before each login attempt
            driver.navigate().refresh();

            // Enter credentials and submit
            driver.findElement(By.id("username")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(password);
            Thread.sleep(2000); // Use explicit wait instead of Thread.sleep in production
            driver.findElement(By.id("submit")).click();

            // Verify login
            String expectedUrl = "https://practicetestautomation.com/logged-in-successfully/";
            String actualUrl = driver.getCurrentUrl();

            if (expectedUrl.equals(actualUrl)) {
                System.out.println("Login success for: " + username);
            } else {
                System.out.println("Login failed for: " + username);
            }
        }

        workbook.close();
        file.close();
    }

    @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
