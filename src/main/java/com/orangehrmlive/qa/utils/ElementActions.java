package com.orangehrmlive.qa.utils;

import org.apache.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class ElementActions {

    private final WebDriver driver;
    private final FluentWait<WebDriver> wait;
    private final static Logger logger= Logger.getLogger(ElementActions.class);

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.wait=new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class);
    }

    // Click an element
    public void click(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
            element.click();
    }
    public void sendKeys(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    // Get text from an element
    public String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
    // Check if element is displayed
    public boolean isDisplayed(By locator) {
            try {
                WebElement element = waitForVisibilityOfElement(locator);
                return element.isDisplayed();
            } catch (Exception e) {
                return false;
            }
    }
    // Wait for element to be visible
    public WebElement waitForVisibilityOfElement(By locator) {
       WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element ;
    }
     // Wait for element to be clickable
    public WebElement waitForElementToBeClickable(By locator) {
        WebElement element= wait.until(ExpectedConditions.elementToBeClickable(locator));
        return element ;
    }
    public void selectVisibleElement(By locator, String visibleText) {
        // 1. اضغط ع الـ dropdown ليفتح
        WebElement dd = wait.until(ExpectedConditions.elementToBeClickable(locator));
        dd.click();

        // 2. انتظر ظهور قائمة الخيارات (role='option' عامة)
        By optionsLocator = By.xpath("//div[@role='option' or contains(@class,'oxd-select-option')]");
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionsLocator));

        // 3. احصل على كل العناصر وابحث عن النص المطلوب
        List<WebElement> options = driver.findElements(optionsLocator);

        WebElement target = null;
        for (WebElement opt : options) {
            String text = opt.getText().trim();
            if (text.equalsIgnoreCase(visibleText.trim())) {
                target = opt;
                break;
            }
        }

        if (target == null) {
            // fallback: حاول البحث ب contains للنص جزئي
            for (WebElement opt : options) {
                if (opt.getText().toLowerCase().contains(visibleText.toLowerCase())) {
                    target = opt;
                    break;
                }
            }
        }

        if (target == null) {
            throw new NoSuchElementException("Option not found: " + visibleText);
        }

        // 4. Scroll the option into view ثم click (نستخدم JS للثبات)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", target);
        // أحيانًا click عادي يفشل بسبب overlay → استخدم JS click كـ fallback
        try {
            wait.until(ExpectedConditions.elementToBeClickable(target)).click();
            logger.info("Clicked on "+visibleText+ " using regular click");
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", target);
            logger.info("Clicked on "+visibleText+ " using JS click");

        }
    }

    public void scrollToViewCentre(WebElement element){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}

