package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class WebDriverFactory {

    public static WebDriver createDriver(String browserName) {
        BrowserType browserType = BrowserType.valueOf(browserName.toUpperCase());

        switch (browserType) {
            case CHROME:
                return createChromeDriver();
            case YANDEX:
                return createYandexDriver();
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }
    }

    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        System.setProperty("webdriver.chrome.driver", "yandexdriver.exe");

        return new ChromeDriver();
    }
}