package org.example;

import org.testng.annotations.Test;
import static org.example.OrangeHRMTestCases.driver;
public class Close {

    @Test(dependsOnMethods = "org.example.Logout.logout")
    public static void closeBrowser() {
        driver.quit ( );
    }
}
