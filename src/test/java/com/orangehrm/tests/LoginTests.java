package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.listeners.TestListener;
import com.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class})
public class LoginTests extends BaseTest {

    @Test(description = "Valid login with demo credentials")
    public void validLogin() {
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        // after login, dashboard should show a link to Dashboard menu (verify presence)
        // We'll assert that login button is no longer visible as a simple check
        Assert.assertFalse(login.isLoginButtonVisible(), "Login button should not be visible after login");
    }
}
