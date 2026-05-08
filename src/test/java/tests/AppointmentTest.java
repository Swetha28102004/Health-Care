package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class AppointmentTest extends BaseTest {

    @Test
    public void bookAppointment() {

        LoginPage lp = new LoginPage(driver);
        lp.login("John Doe", "ThisIsNotAPassword");

        AppointmentPage ap = new AppointmentPage(driver);
        ap.selectFacility("Hongkong CURA Healthcare Center");
        ap.selectDate("20/12/2026");
        ap.enterComment("Normal booking");
        ap.bookAppointment();

        ConfirmationPage cp = new ConfirmationPage(driver);
        Assert.assertTrue(cp.isDisplayed());
    }

    @Test
    public void bookWithAdmission() {

        LoginPage lp = new LoginPage(driver);
        lp.login("John Doe", "ThisIsNotAPassword");

        AppointmentPage ap = new AppointmentPage(driver);
        ap.selectFacility("Tokyo CURA Healthcare Center");
        ap.selectDate("22/12/2026");
        ap.enableAdmission(); // 🔥 FIXED
        ap.enterComment("Admission required");
        ap.bookAppointment();

        ConfirmationPage cp = new ConfirmationPage(driver);
        Assert.assertTrue(cp.isDisplayed());
    }
}