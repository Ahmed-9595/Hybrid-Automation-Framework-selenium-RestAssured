package com.orangehrmlive.qa.pages;

import com.orangehrmlive.qa.utils.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class PIMPage {
    private WebDriver driver;
    private ElementActions actions;

    private final By pimBtn = By.xpath("//span[text()='PIM']");
    private final By searchInput = By.xpath("//label[text()='Employee Id']/../following-sibling::div/input");
    private final By searchBtn = By.cssSelector("button[type='submit']");
    private final By editBtn = By.xpath("(//i[contains(@class,'bi-pencil')])[1]");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Open PIM page")
    public PIMPage openPIM() {
        actions.click(pimBtn);
        return this;
    }

    @Step("Search Employee with ID: {id}")
    public PIMPage searchEmployee(String id) {
        actions.sendKeys(searchInput, id);
        actions.click(searchBtn);
        return this;
    }

    @Step("Open Employee Details")
    public void openEmployeeDetails() {
        actions.click(editBtn);
    }
}
