package testngpkg;

import org.testng.annotations.Test;

public class Prioritypgm2 {

    @Test(priority = 3)
    public void abc() {
        System.out.println("abc method");
    }

    @Test(priority = 1)
    public void xyz() {
        System.out.println("xyz method");
    }

    @Test(priority = 2)
    public void lmn() {
        System.out.println("lmn method");
    }
}
