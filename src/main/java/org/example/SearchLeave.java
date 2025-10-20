package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

public class SearchLeave extends OrangeHRMTestCases{

    @Parameters("searchName")
    @Test(dependsOnMethods = "org.example.OrangeHRMTestCases.loginToApplication")
    public void searchLeave(String name) throws InterruptedException {
        OrangeHRMTestCases.driver.manage ( ).timeouts ( ).implicitlyWait ( 10, TimeUnit.SECONDS );
        OrangeHRMTestCases.driver.findElement( By.xpath ( "//span[text()='PIM']" )).click ();
        OrangeHRMTestCases.driver.manage ( ).timeouts ( ).implicitlyWait ( 10, TimeUnit.SECONDS );
        Thread.sleep ( 1000 );
        OrangeHRMTestCases.driver.findElement(By.cssSelector("button.oxd-icon-button")).click ( );
        Thread.sleep ( 1000 );
        OrangeHRMTestCases.driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(name );
    }
}
