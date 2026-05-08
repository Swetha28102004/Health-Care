package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class AppointmentPage extends BasePage {

    public AppointmentPage(WebDriver driver) {
        super(driver);
    }

    By facility = By.id("combo_facility");
    By readmission = By.id("chk_hospotal_readmission");
    By date = By.id("txt_visit_date");
    By comment = By.id("txt_comment");
    By bookBtn = By.id("btn-book-appointment");

    public void selectFacility(String value) {
        new Select(waitForElement(facility)).selectByVisibleText(value);
    }

    public void selectDate(String value) {
        type(date, value);
    }

    public void enterComment(String text) {
        type(comment, text);
    }

    public void enableAdmission() {
        // 🔥 FIX: JS click (avoids overlay issue)
        jsClick(readmission);
    }

    public void bookAppointment() {
        click(bookBtn);
    }
}