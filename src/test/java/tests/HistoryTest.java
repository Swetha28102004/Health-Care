package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class HistoryTest extends BaseTest {

    @Test
    public void verifyHistoryLoaded() {

        LoginPage lp = new LoginPage(driver);
        lp.login("John Doe", "ThisIsNotAPassword");

        // 🔥 IMPORTANT: ensure navigation happens properly
        driver.get("https://katalon-demo-cura.herokuapp.com/history.php");

        HistoryPage hp = new HistoryPage(driver);

        Assert.assertTrue(hp.isLoaded(), "History page not loaded");
    }
}