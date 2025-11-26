package listener;

import base.TestBase;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {
    private static final Logger logger = Logger.getLogger(TestListener.class);
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error(" Test FAILED: " + result.getName());  // اسم الاختبار الفاشل
        logger.error(" Class: " + result.getTestClass().getName());  // اسم الكلاس
        logger.error(" Reason: " + result.getThrowable());  // سبب الفشل
        captureScreenshot(result.getName(), TestBase.getDriver());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(" Test Skipped: " + result.getName());
    }

    public static void captureScreenshot(String testName, WebDriver driver) {
        if (driver == null) {
            System.out.println(" WebDriver is null, cannot capture screenshot.");
            return;
        }

        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String filePath = "screenshots/" + testName + "_" + timestamp + ".png";
        try {
            FileUtils.copyFile(screenshot, new File(filePath));
            System.out.println(" Screenshot saved: " + filePath);
            // إرفاق الصورة مباشرة إلى تقرير Allure
            byte[] fileContent = FileUtils.readFileToByteArray(screenshot);
            Allure.addAttachment(testName + "_" + timestamp, new ByteArrayInputStream(fileContent));

        } catch (IOException e) {
            System.err.println(" Error capturing screenshot: " + e.getMessage());
        }
    }
    public static void cleanScreenshotFolder() {
        File screenshotFolder = new File("screenshots");

        if (screenshotFolder.exists() && screenshotFolder.isDirectory()) {
            try {
                FileUtils.deleteDirectory(screenshotFolder);
                logger.info(" Screenshot folder cleaned: " + screenshotFolder.getAbsolutePath());
            } catch (IOException e) {
                logger.error(" Failed to clean screenshot folder: " + e.getMessage());
            }
        } else {
            logger.info(" Screenshot folder does not exist: " + screenshotFolder.getAbsolutePath());
        }
    }}
