package com.orangehrmlive.qa.pages;

import com.orangehrmlive.qa.utils.ElementActions;
import com.orangehrmlive.qa.utils.TestSessionData;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
public class LoginPage {
    private WebDriver driver;
    private ElementActions actions;
    private static final Logger logger = Logger.getLogger(LoginPage.class);

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Login with username: {user} and password: {pass}")
    public void login(String user, String pass) {
        logger.info("Start login process");
        actions.sendKeys(username, user);
        actions.sendKeys(password, pass);
        actions.click(loginBtn);
    }

    @Step("Capture session cookie")
    public void captureSessionCookie() {
        Cookie cookie = driver.manage().getCookieNamed("orangehrm");
        if (cookie != null) {
            System.out.println("cookie: " + cookie.getValue());
            TestSessionData.setSessionCookie(cookie.getValue());
        }
    }
}
