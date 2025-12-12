package testngpkg;

import org.testng.annotations.Test;

public class Dependsonmethods {
    @Test
    public void reg() {
        System.out.println("reg method");
    }

    @Test(dependsOnMethods="reg")
    public void log() {
        System.out.println("log method");
    }

    @Test(dependsOnMethods= {"reg","log"})
    public void home() {
        System.out.println("home method");
    }
}