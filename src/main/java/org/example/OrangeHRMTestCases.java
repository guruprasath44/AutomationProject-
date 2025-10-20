package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;


public class OrangeHRMTestCases {
     static WebDriver driver = new ChromeDriver ( );
    ChromeOptions options = new ChromeOptions ( );
    @Parameters({"userName", "password"})
    @Test(priority = 1)
    public void loginToApplication(String username, String password) {
        options.addArguments ( "--incognito" );
        driver.get ( "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login" );
        driver.manage ( ).window ( ).maximize ( );
        driver.manage ( ).timeouts ( ).implicitlyWait ( 30, TimeUnit.SECONDS );
        driver.findElement ( By.name ( "username" ) ).sendKeys ( username );
        driver.findElement ( By.name ( "password" ) ).sendKeys ( password );
        driver.findElement ( By.xpath ( "//button[@type='submit']" ) ).click ( );
    }

}

