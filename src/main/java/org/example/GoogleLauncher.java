package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleLauncher {
    @Test(invocationCount = 2)
    public void launch() {
        // Setup ChromeDriver automatically
        WebDriver driver = new ChromeDriver();
        // Navigate to google.com
        driver.get("https://www.google.com");
        driver.quit();
    }

}