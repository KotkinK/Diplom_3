package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver, WebDriverWait wait) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null in " + this.getClass().getSimpleName());
        }
        if (wait == null) {
            throw new IllegalArgumentException("Wait cannot be null in " + this.getClass().getSimpleName());
        }
        this.driver = driver;
        this.wait = wait;
    }

    protected void clickOnButton(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void typeInField(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    public boolean isElementVisible(By locator){
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element != null && element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementVisibleInContainer(By elementLocator, By containerLocator) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement container = driver.findElement(containerLocator);
            WebElement element = driver.findElement(elementLocator);

            Double containerTop = ((Number) js.executeScript(
                    "return arguments[0].getBoundingClientRect().top;", container)).doubleValue();
            Double containerBottom = ((Number) js.executeScript(
                    "return arguments[0].getBoundingClientRect().bottom;", container)).doubleValue();

            Double elementTop = ((Number) js.executeScript(
                    "return arguments[0].getBoundingClientRect().top;", element)).doubleValue();
            Double elementBottom = ((Number) js.executeScript(
                    "return arguments[0].getBoundingClientRect().bottom;", element)).doubleValue();

            boolean isVisible = elementTop >= containerTop - 1 && elementBottom <= containerBottom + 1;

            return isVisible;
        } catch (Exception e) {
            System.out.println("Error checking visibility: " + e.getMessage());
            return false;
        }
    }
}
