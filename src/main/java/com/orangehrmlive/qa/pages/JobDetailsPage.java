package com.orangehrmlive.qa.pages;

import com.orangehrmlive.qa.utils.ElementActions;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class JobDetailsPage {
    private WebDriver driver;
    private ElementActions actions;
    private static final Logger logger = Logger.getLogger(JobDetailsPage.class);

    public JobDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    // Locators
    private final By jobTab = By.xpath("//a[text()='Job']");
    private final By jobTitleDropdown = By.xpath("//label[text()='Job Title']/following::div[contains(@class,'oxd-select-text-input')]");
    private final By employmentStatusDropdown = By.xpath("//label[text()='Employment Status']/following::div[contains(@class,'oxd-select-text-input')]");
    private final By subUnitDropdown = By.xpath("//label[text()='Sub Unit']/following::div[contains(@class,'oxd-select-text-input')]");
    private final By locationDropdown = By.xpath("//label[text()='Location']/following::div[contains(@class,'oxd-select-text-input')]");
    private final By includeContractCheckbox = By.cssSelector(".oxd-switch-wrapper> label");
    private final By joinedDateInput = By.xpath("//label[text()='Joined Date']/following::input[@placeholder='yyyy-dd-mm']");
    private final By contractStartDateInput = By.xpath("//label[text()='Contract Start Date']/following::input[@placeholder='yyyy-dd-mm']");
    private final By contractEndDateInput = By.xpath("//label[text()='Contract End Date']/following::input[@placeholder='yyyy-dd-mm']");
    private final By saveButton = By.xpath("//button[@type='submit' and contains(.,'Save')]");
    private final By successMessage = By.xpath("//div[contains(@class,'oxd-toast-content') and contains(.,'Successfully Updated')]");

    @Step("Open Job Tab")
    public JobDetailsPage openJobTab() {
        logger.info("Opening Job tab.");
        actions.click(jobTab);
        return this;
    }

    @Step("Fill Job Details with joinedDate={joinedDate}, jobTitle={jobTitle}, employmentStatus={employmentStatus}, subUnit={subUnit}, location={location}")
    public JobDetailsPage fillJobDetails(String joinedDate, String jobTitle, String employmentStatus, String subUnit,
                                         String location) {
        logger.info("Fill Job Details field started. joinedDate=" + joinedDate + ", jobTitle=" + jobTitle
                + ", employmentStatus=" + employmentStatus + ", subUnit=" + subUnit + ", location=" + location);

        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy"); // فورمات الستيرنج الأصلي
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-dd-MM");

        LocalDate joinedDateLocal = LocalDate.parse(joinedDate, inputFormatter);
        joinedDate =joinedDateLocal.format(formatter);

        actions.sendKeys(joinedDateInput, joinedDate);
        logger.info("Entered joined date: which follow the format 'yyyy-dd-MM' " + joinedDate);

        actions.selectVisibleElement(jobTitleDropdown, jobTitle);
        logger.info("Selected job title: " + jobTitle);

//        actions.selectVisibleElement(employmentStatusDropdown, employmentStatus);
//        logger.info("Selected employment status: " + employmentStatus);

        actions.selectVisibleElement(subUnitDropdown, subUnit);
        logger.info("Selected sub unit: " + subUnit);

        actions.selectVisibleElement(locationDropdown, location);
        logger.info("Selected location: " + location);

        actions.click(includeContractCheckbox);
        logger.info("Checked include contract checkbox.");

        LocalDate today = LocalDate.now();
        LocalDate nextYear = today.plusYears(1);

        actions.sendKeys(contractStartDateInput, today.format(formatter));
        logger.info("Contract start date follow the format 'yyyy-dd-MM' and set to: " + today.format(formatter));

        actions.sendKeys(contractEndDateInput, nextYear.format(formatter));
        logger.info("Contract end date follow the format 'yyyy-dd-MM' and set to: " + nextYear.format(formatter));

        return this;
    }

    @Step("Click Save button on Job Details page")
    public JobDetailsPage clickSave() {
        logger.info("Clicking Save button on Job Details.");
        actions.click(saveButton);
        return this;
    }

    @Step("Verify Success Message is displayed on Job Details page")
    public boolean verifySuccessMessage() {
        try {
            boolean displayed = actions.isDisplayed(successMessage);
            boolean successTextVisible = actions.getText(successMessage).contains("Successfully");
            logger.info("Verify success message displayed: " + displayed);
            logger.info("Verify success message Text displayed: " + successTextVisible);
            return displayed && successTextVisible;
        } catch (Exception e) {
            logger.error("Error while verifying Success message");
            return false;
        }
    }
}
