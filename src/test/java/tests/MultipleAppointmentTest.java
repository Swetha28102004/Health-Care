package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AppointmentPage;
import pages.HistoryPage;
import pages.LoginPage;

public class MultipleAppointmentTest extends BaseTest {

    @Test
    public void bookTwoAppointmentsAndVerifyHistory() {

        // Login
        LoginPage lp = new LoginPage(driver);
        lp.login("John Doe", "ThisIsNotAPassword");

        // ---------------- FIRST APPOINTMENT ----------------
        AppointmentPage ap = new AppointmentPage(driver);
        ap.selectFacility("Hongkong CURA Healthcare Center");
        ap.selectDate("25/12/2026");
        ap.enterComment("First appointment");
        ap.bookAppointment();

        driver.navigate().back(); // go back to appointment page

        // ---------------- SECOND APPOINTMENT ----------------
        ap.selectFacility("Tokyo CURA Healthcare Center");
        ap.selectDate("28/12/2026");
        ap.enterComment("Second appointment");
        ap.bookAppointment();

        // ---------------- HISTORY CHECK ----------------
        driver.get("https://katalon-demo-cura.herokuapp.com/history.php");

        HistoryPage hp = new HistoryPage(driver);

        Assert.assertTrue(hp.isLoaded(), "History page not loaded");

        // At least 2 appointments should exist
        Assert.assertTrue(hp.getAppointmentCount() >= 2,
                "Less than 2 appointments found in history");

        System.out.println("Total Appointments: " + hp.getAppointmentCount());
    }
}