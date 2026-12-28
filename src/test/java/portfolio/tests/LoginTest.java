package portfolio.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import portfolio.base.BaseTest;
import portfolio.pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test(groups = {"smoke", "regression"})
    public void validLoginShowsDashboard() {
        LoginPage page = new LoginPage(driver());
        page.login("demo-user", "demo-pass");
        Assert.assertTrue(page.dashboardVisible(), "Dashboard should be visible");
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][] {
            {"wrong-user", "demo-pass", "Invalid credentials"},
            {"demo-user", "wrong-pass", "Invalid credentials"},
            {"", "demo-pass", "Username and password are required"},
            {"demo-user", "", "Username and password are required"}
        };
    }

    @Test(dataProvider = "invalidCredentials", groups = "regression")
    public void invalidLoginShowsError(String user, String pass, String expected) {
        LoginPage page = new LoginPage(driver());
        page.login(user, pass);
        Assert.assertEquals(page.errorMessage(), expected, "Wrong validation message");
    }

    @Test(groups = "regression")
    public void logoutReturnsToLogin() {
        LoginPage page = new LoginPage(driver());
        page.login("demo-user", "demo-pass");
        Assert.assertTrue(page.dashboardVisible());
        page.logout();
        Assert.assertTrue(page.loginFormVisible(), "Login form should return after logout");
    }
}
