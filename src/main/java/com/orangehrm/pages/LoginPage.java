package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;
    private WaitUtil wait;

    private By username = By.name("username");
    private By password = By.name("password");
    private By loginBtn = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15);
    }

    public void enterUsername(String user) {
        WebElement el = wait.waitForElementVisible(username);
        el.clear();
        el.sendKeys(user);
    }

    public void enterPassword(String pass) {
        WebElement el = wait.waitForElementVisible(password);
        el.clear();
        el.sendKeys(pass);
    }

    public void clickLogin() {
        wait.waitForElementClickable(loginBtn).click();
    }

    public boolean isLoginButtonVisible() {
        return wait.waitForElementVisible(loginBtn).isDisplayed();
    }
}
