package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Anotationpgrms {

    @BeforeTest
    public void beforetestmthd() {
        System.out.println("@BeforeTest method");
    }

    @BeforeMethod
    public void beforemethodmthd() {
        System.out.println("@BeforeMethod method");
    }

    @Test
    public void testmthd1() {
        System.out.println("@Test method 1");
    }

    @Test
    public void testmthd2() {
        System.out.println("@Test method 2");
    }
    @Test
    public void testmthd3() {
        System.out.println("@Test method 3");
}
    @AfterMethod
    public void aftermethodmthd() {
        System.out.println("@Aftermethod method");
    }

    @AfterTest
    public void aftertestmthd() {
        System.out.println("@Aftertest method");
    }

}
