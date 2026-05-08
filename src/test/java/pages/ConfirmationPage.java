package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage extends BasePage {

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    By header = By.xpath("//h2[contains(text(),'Appointment')]");
    By facility = By.id("facility");
    By date = By.id("visit_date");
    By admission = By.id("hospital_readmission");

    public boolean isDisplayed() {
        return waitForElement(header).isDisplayed();
    }

    public String getFacility() {
        return waitForElement(facility).getText();
    }

    public String getDate() {
        return waitForElement(date).getText();
    }

    public String getAdmission() {
        return waitForElement(admission).getText();
    }
}