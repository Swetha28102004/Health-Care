package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // Locators
    By makeAppointmentBtn = By.id("btn-make-appointment");
    By menuBtn = By.id("menu-toggle");
    By loginLink = By.linkText("Login");

    By username = By.id("txt-username");
    By password = By.id("txt-password");
    By loginBtn = By.id("btn-login");

    By appointmentHeader = By.xpath("//h2[contains(text(),'Make Appointment')]");
    By errorMessage = By.xpath("//p[contains(text(),'Login failed')]");

    By logoutLink = By.linkText("Logout");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Navigate to login page
    public void openLoginPage() {
        waitForClickable(makeAppointmentBtn).click();
    }

    public void enterUsername(String user) {
        waitForElement(username).clear();
        waitForElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        waitForElement(password).clear();
        waitForElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        waitForClickable(loginBtn).click();
    }

    // Full login flow
    public void login(String user, String pass) {
        openLoginPage();
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    // Validate successful login
    public boolean isAppointmentPageDisplayed() {
        return waitForElement(appointmentHeader).isDisplayed();
    }

    // Error message
    public String getErrorMessage() {
        return waitForElement(errorMessage).getText();
    }

    // Logout FIXED (no click intercepted issue)
    public void logout() {

        waitForClickable(menuBtn).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink));

        try { Thread.sleep(1000); } catch (Exception e) {}

        WebElement logout = driver.findElement(logoutLink);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", logout);
    }

    // Optional: check login page
    public boolean isLoginPageDisplayed() {
        return waitForElement(loginBtn).isDisplayed();
    }
}