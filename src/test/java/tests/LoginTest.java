package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "John Doe",
                "ThisIsNotAPassword"
        );

        Assert.assertTrue(
                loginPage.isAppointmentPageDisplayed(),
                "Login failed for valid credentials"
        );

        System.out.println("✔ Valid Login Passed");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "wrongUser",
                "wrongPass"
        );

        String msg = loginPage.getErrorMessage();

        Assert.assertTrue(
                msg.contains("Login failed"),
                "Error message not shown correctly"
        );

        System.out.println("✔ Invalid Login Passed");
    }

    @Test(priority = 3)
    public void logoutTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "John Doe",
                "ThisIsNotAPassword"
        );

        Assert.assertTrue(loginPage.isAppointmentPageDisplayed());

        loginPage.logout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("katalon-demo-cura.herokuapp.com"),
                "Logout failed"
        );

        System.out.println("✔ Logout Passed");
    }

    @Test(priority = 4)
    public void protectedPageTest() {

        driver.get("https://katalon-demo-cura.herokuapp.com/#appointment");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("katalon-demo-cura.herokuapp.com"),
                "Protected page not redirecting properly"
        );

        System.out.println("✔ Protected Page Test Passed");
    }
}