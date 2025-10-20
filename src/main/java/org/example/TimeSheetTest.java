package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.example.OrangeHRMTestCases;
import java.util.concurrent.TimeUnit;

import static org.example.OrangeHRMTestCases.driver;

public class TimeSheetTest {

    @Test(dependsOnMethods = "org.example.OrangeHRMTestCases.loginToApplication")
    public void searchTimesheet() {
        // Click on Time tab
       driver.manage ( ).timeouts ( ).implicitlyWait ( 30, TimeUnit.SECONDS );
        driver.findElement ( By.xpath ("//button[@class='oxd-icon-button oxd-main-menu-button']")).click();
        driver.manage ( ).timeouts ( ).implicitlyWait ( 10, TimeUnit.SECONDS );
        driver.findElement ( By.xpath ("//span[text()='Time']")).click();
        // enter employee name
       driver.findElement ( By.xpath("//input[@placeholder='Type for hints...']")).sendKeys ( "John Doe" );
        //view button
       driver.findElement ( By.xpath ( "//button[@type='submit']" ) ).click ( );
    }
}
