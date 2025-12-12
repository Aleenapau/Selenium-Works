package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Mouseactions {

    WebDriver driver;
    Actions actions;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        actions = new Actions(driver);
        driver.get("https://webdriveruniversity.com/Actions/index.html");
    }

    @Test(priority = 1)
    public void testDragAndDrop() {
        WebElement dragMe = driver.findElement(By.id("draggable"));
        WebElement dropHere = driver.findElement(By.id("droppable"));
        actions.dragAndDrop(dragMe, dropHere).perform();
        System.out.println("Drag and drop performed successfully.");
    }

    @Test(priority = 2)
    public void testDoubleClick() {
        WebElement doubleClickMe = driver.findElement(By.id("double-click"));
        actions.doubleClick(doubleClickMe).perform();
        System.out.println("Double click performed successfully.");
    }

    @Test(priority = 3)
    public void testMoveToElement() {
        WebElement clickHoldBox = driver.findElement(By.id("click-box"));
        actions.moveToElement(clickHoldBox).perform();
        System.out.println("Moved to element successfully.");
    }

    @Test(priority = 4)
    public void testContextClick() {
        WebElement clickHoldBox = driver.findElement(By.id("click-box"));
        actions.contextClick(clickHoldBox).perform();
        System.out.println("Context click (right click) performed successfully.");
    }

    @Test(priority = 5)
    public void testClickAndHold() {
        WebElement clickHoldBox = driver.findElement(By.id("click-box"));
        actions.clickAndHold(clickHoldBox)
               .pause(Duration.ofSeconds(2))
               .release()
               .perform();
        System.out.println("Click and hold performed successfully.");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
