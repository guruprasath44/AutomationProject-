package org.example;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;
import static org.example.OrangeHRMTestCases.driver;
public class Logout {

    @Test(dependsOnMethods = "org.example.TimeSheetTest.searchTimesheet")
    public static void logout() {
        driver.findElement ( By.className ( "oxd-userdropdown-tab" ) ).click ( );
        driver.manage ( ).timeouts ( ).implicitlyWait ( 30, TimeUnit.SECONDS );
        driver.findElement ( By.linkText ( "Logout" ) ).click ( );
    }
}
