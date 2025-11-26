package com.orangehrmlive.qa.pages;

import com.orangehrmlive.qa.utils.ConfigUtils;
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

    private final By loginForm = By.cssSelector(".orangehrm-login-slot");
    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    private static final int MAX_RETRIES = 5;

    public LoginPage navigateToLoginPage() {
        String loginUrl = ConfigUtils.getInstance().getUrl("loginUrl");
        final int MAX_RETRIES = 3; // or use a class-level constant

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                driver.get(loginUrl);

                if (actions.isDisplayed(loginForm)) {
                    logger.info("Login form found on attempt " + attempt);
                    return this;
                } else {
                    logger.warn("Login form NOT found on attempt " + attempt);
                }
            } catch (Exception e) {
                logger.error("Error on attempt " + attempt + ": " + e.getMessage());
            }

        }

        throw new RuntimeException("Login form not found the website may be down ");
    }


    @Step("Login with username: {user} and password: {pass}")
    public LoginPage login(String user, String pass) {
        logger.info("Start login process");
        actions.sendKeys(username, user);
        actions.sendKeys(password, pass);
        actions.click(loginBtn);
        return this ;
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
