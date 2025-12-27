package com.portfolio.autotests.web.driver;

import com.portfolio.autotests.config.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public final class WebDriverFactory {

    private WebDriverFactory() {
    }

    public static WebDriver create() {
        TestConfig cfg = TestConfig.get();

        String browser = cfg.getString("web.browser", "chrome").toLowerCase();
        boolean headless = cfg.getBoolean("web.headless", true);

        int width = cfg.getInt("web.windowWidth", 1920);
        int height = cfg.getInt("web.windowHeight", 1080);
        int timeoutSeconds = cfg.getInt("web.timeoutSeconds", 15);

        WebDriver driver;

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions ff = new FirefoxOptions();
                if (headless) {
                    ff.addArguments("-headless");
                }
                driver = new FirefoxDriver(ff);
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edge = new EdgeOptions();
                if (headless) {
                    edge.addArguments("--headless=new");
                }
                edge.addArguments("--window-size=" + width + "," + height);
                driver = new EdgeDriver(edge);
                break;

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chrome = new ChromeOptions();
                if (headless) {
                    chrome.addArguments("--headless=new");
                }
                chrome.addArguments("--window-size=" + width + "," + height);
                chrome.addArguments("--no-sandbox");
                chrome.addArguments("--disable-dev-shm-usage");
                driver = new ChromeDriver(chrome);
                break;
        }

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeoutSeconds * 2L));
        return driver;
    }
}
