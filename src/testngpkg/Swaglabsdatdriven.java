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

public class Swaglabsdatdriven {

    WebDriver driver;

    @BeforeTest
    public void beforeTest() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void loginTest() throws IOException, InterruptedException {

        FileInputStream file = new FileInputStream( "C:\\Users\\HP\\OneDrive\\Desktop\\SELENIUM WORKS\\login_details.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheet("login");
        int rowCount = sheet.getLastRowNum();

        for (int i = 1; i <= rowCount; i++) {

            String username = sheet.getRow(i).getCell(0).getStringCellValue();
            String password = sheet.getRow(i).getCell(1).getStringCellValue();

            System.out.println("Username: " + username);
            System.out.println("Password: " + password);

            // Refresh the page before each test
            driver.navigate().refresh();

            // Enter user credentials
            driver.findElement(By.id("user-name")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(password);

            Thread.sleep(2000);
            driver.findElement(By.id("login-button")).click();

            // Verification
            String expectedUrl = "https://www.saucedemo.com/inventory.html";
            String actualUrl = driver.getCurrentUrl();

            if (expectedUrl.equals(actualUrl)) {
                System.out.println("Login SUCCESS for: " + username);
            } else {
                System.out.println("Login FAILED for: " + username);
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
