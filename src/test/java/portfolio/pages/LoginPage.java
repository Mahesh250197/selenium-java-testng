package portfolio.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Keep locators and UI interactions out of the test class. */
public final class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By submit = By.id("submit");
    private final By error = By.id("error");
    private final By dashboard = By.id("dashboard");
    private final By logout = By.id("logout");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void login(String user, String pass) {
        var userField = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        userField.clear();
        userField.sendKeys(user);
        var passwordField = driver.findElement(password);
        passwordField.clear();
        passwordField.sendKeys(pass);
        wait.until(ExpectedConditions.elementToBeClickable(submit)).click();
    }

    public String errorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText();
    }

    public boolean dashboardVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboard)).isDisplayed();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
    }

    public boolean loginFormVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(username)).isDisplayed();
    }
}
