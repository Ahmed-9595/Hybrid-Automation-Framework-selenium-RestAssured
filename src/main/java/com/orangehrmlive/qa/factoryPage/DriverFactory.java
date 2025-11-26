package com.orangehrmlive.qa.factoryPage;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
public class DriverFactory {

    public WebDriver initialization() {
        WebDriver driver;
        String browser = System.getProperty("browser", "chrome");
        String headless = System.getProperty("headless", "false");

        boolean isHeadless = Boolean.parseBoolean(headless);
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--force-device-scale-factor=0.8");
                chromeOptions.addArguments("--high-dpi-support=0.8");

                if (isHeadless) {
                    chromeOptions.addArguments("--headless=new"); // or --headless
                }
                // إنشاء الـ driver بعد إعداد جميع الخيارات
                ChromeDriver chromeDriver = new ChromeDriver(chromeOptions);
                driver = chromeDriver;
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addPreference("layout.css.devPixelsPerPx", "0.8");
                if (isHeadless) {
                    firefoxOptions.addArguments("--headless");
                }
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                WebDriverManager.chromedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();

                // إضافة الخيارات قبل إنشاء الـ driver
                edgeOptions.addArguments("--force-device-scale-factor=0.8");
                edgeOptions.addArguments("--high-dpi-support=0.8");
                if (isHeadless) {
                    edgeOptions.addArguments("--headless=new"); // or --headless
                }
                EdgeDriver edgeDriver = new EdgeDriver(edgeOptions);
                driver = edgeDriver;
                break;
            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();
        return driver;
    }
}
