package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HistoryPage extends BasePage {

    public HistoryPage(WebDriver driver) {
        super(driver);
    }

    // 🔥 FIX: stable locator instead of id
    By historyTable = By.tagName("table");
    By rows = By.xpath("//table//tr");

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(historyTable)).isDisplayed();
    }

    public int getAppointmentCount() {
        return driver.findElements(rows).size() - 1;
    }
}