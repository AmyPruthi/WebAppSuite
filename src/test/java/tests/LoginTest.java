package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("tomsmith", "SuperSecretPassword!");

        String successMsg = loginPage.getSuccessMessage();
        Assert.assertTrue(successMsg.contains("You logged into a secure area!"),
                "Expected success message not found!");
    }

    @Test
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrongUser", "wrongPass");

        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Your username is invalid!") ||
                          errorMsg.contains("Your password is invalid!"),
                "Expected error message not found!");
    }
}
