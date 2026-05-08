package tests;

import org.testng.annotations.Test;
import pages.LoginPage;

public class ValidationTest extends BaseTest {

    @Test
    public void emptyLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.login("", "");
    }
}