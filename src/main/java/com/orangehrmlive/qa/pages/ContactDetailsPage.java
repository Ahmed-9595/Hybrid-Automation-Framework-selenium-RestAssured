package com.orangehrmlive.qa.pages;

import com.orangehrmlive.qa.utils.ElementActions;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
public class ContactDetailsPage {
    private WebDriver driver;
    private ElementActions actions;
    WebDriverWait wait;
    private static final Logger logger = Logger.getLogger(ContactDetailsPage.class);

    private final By contactTab = By.xpath("//a[text()='Contact Details']");
    private final By street1 = By.xpath("//label[text()='Street 1']/../following-sibling::div/input");
    private final By street2 = By.xpath("//label[text()='Street 2']/../following-sibling::div/input");
    private final By city = By.xpath("//label[text()='City']/../following-sibling::div/input");
    private final By state = By.xpath("//label[text()='State/Province']/../following-sibling::div/input");
    private final By zip = By.xpath("//label[text()='Zip/Postal Code']/../following-sibling::div/input");
    private final By mobile = By.xpath("//label[text()='Mobile']/../following-sibling::div/input");
    private final By email = By.xpath("//label[text()='Work Email']/../following-sibling::div/input");

    private final By saveBtn = By.cssSelector("button[type='submit']");
    private final By successMsg = By.xpath("//div[contains(@class,'oxd-toast-content') and contains(.,'Successfully Updated')]");

    private final By addAttachmentBtn = By.xpath("//button[text()=' Add ']");
    private final By fileUpload = By.xpath("//input[@type='file']");
    private final By upload_SaveBtn = By.cssSelector("div[class='orangehrm-attachment'] button[type='submit']");
    private final By attachmentsGrid = By.xpath("//div[@class='orangehrm-attachment']//div[@class='oxd-table-card']");

    public ContactDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Step("Open Contact Tab")
    public ContactDetailsPage openContactTab() {
        logger.info("Opening Contact tab.");
        actions.click(contactTab);
        return this;
    }

    @Step("Fill Contact Details: street1={s1}, street2={s2}, city={c}, state={st}, zip={z}, mobile={mob}, email={mail}")
    public ContactDetailsPage fillContact(String s1, String s2, String c, String st, String z, String mob, String mail) {
        logger.info("Filling contact details. street1=" + s1 + ", street2=" + s2 + ", city=" + c + ", state=" + st + ", zip=" + z + ", mobile=" + mob + ", email=" + mail);
        actions.sendKeys(street1, s1);
        actions.sendKeys(street2, s2);
        actions.sendKeys(city, c);
        actions.sendKeys(state, st);
        actions.sendKeys(zip, z);
        actions.sendKeys(mobile, mob);
        actions.sendKeys(email, mail);
        return this;
    }

    @Step("Click Save button on Contact Details")
    public ContactDetailsPage save() {
        logger.info("Clicking save button on Contact Details.");
        actions.click(saveBtn);
        return this;
    }

    @Step("Verify Success Message is displayed on Contact Details page")
    public boolean verifySuccess() {
        try {
            boolean displayed = actions.isDisplayed(successMsg);
            boolean successTextVisible = actions.getText(successMsg).contains("Successfully");
            logger.info("Verify success message displayed: " + displayed);
            logger.info("Verify success message Text displayed: " + successTextVisible);
            return displayed && successTextVisible;
        } catch (Exception e) {
            logger.error("Error while verifying Success message");
            return false;
        }
    }

    @Step("Upload File: {path}")
    public void uploadFile(String path) {
        logger.info("Uploading file from path: " + path);
        actions.click(addAttachmentBtn);
        driver.findElement(fileUpload).sendKeys(path);
        actions.click(upload_SaveBtn);
    }

    @Step("Get number of attachments in grid")
    public int getAttachmentCount() {
        try {
            logger.info("Getting attachment count from grid.");
            List<WebElement> records = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(attachmentsGrid));
            int size = records.size();
            logger.info("Attachment count: " + size);
            return size;
        } catch (Exception e) {
            logger.error("Error while getting the attachment record: " + e.getMessage());
            return 0;
        }
    }
}
