package portfolio.base;

import java.net.URL;
import java.util.Objects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/** One isolated browser per test method/thread; no shared driver state. */
public abstract class BaseTest {
    private final ThreadLocal<WebDriver> drivers = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1280,900", "--disable-dev-shm-usage", "--no-sandbox");
        String binary = System.getProperty("chrome.binary", "");
        if (!binary.isBlank()) options.setBinary(binary);
        WebDriver driver = new ChromeDriver(options);
        drivers.set(driver);
        URL fixture = Objects.requireNonNull(getClass().getResource("/demo/login.html"), "Demo fixture missing");
        driver.get(fixture.toExternalForm());
    }

    protected WebDriver driver() {
        return Objects.requireNonNull(drivers.get(), "Driver not initialized");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = drivers.get();
        try {
            if (driver != null) driver.quit();
        } finally {
            drivers.remove();
        }
    }
}
