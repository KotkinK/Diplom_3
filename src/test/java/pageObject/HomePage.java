package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage{

    public final static String MAIN_URL = "https://stellarburgers.education-services.ru/";

    private final By createBurgerHeader = By.cssSelector(".text.text_type_main-large.mb-5.mt-10");
    private final By personalAccountButton = By.xpath(".//nav/a[@class='AppHeader_header__link__3D_hX']");
    private final By loginButton = By.cssSelector(".button_button__33qZ0.button_button_type_primary__1O7Bx.button_button_size_large__G21Vg"); //Оформить заказ
    private final By bunsButton = By.xpath(".//span[text()='Булки']/..");
    private final By sauceButton = By.xpath(".//span[text()='Соусы']/..");
    private final By fillingsButton = By.xpath(".//span[text()='Начинки']/..");
    private final By firstBun = By.xpath("//h2[text()='Булки']/following-sibling::ul//a[1]");
    private final By firstSauce = By.xpath("//h2[text()='Соусы']/following-sibling::ul//a[1]");
    private final By firstFilling = By.xpath("//h2[text()='Начинки']/following-sibling::ul//a[1]");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void clickOnPersonalAccountButton(){
        clickOnButton(personalAccountButton);
    }

    public void clickOnLoginButton(){
        clickOnButton(loginButton);
    }

    public void clickOnBunsButton(){
        clickOnButton(bunsButton);
    }

    public void clickOnSauceButton(){
        clickOnButton(sauceButton);
    }

    public void clickOnFillingButton(){
        clickOnButton(fillingsButton);
    }

    public boolean isHomePageLoaded() {
        return isElementVisible(createBurgerHeader) &&
                driver.getCurrentUrl().equals(MAIN_URL);
    }

    public boolean isFirstItemVisibleInSection(String sectionName) {
        By itemLocator;
        switch (sectionName) {
            case "Булки":
                itemLocator = firstBun;
                break;
            case "Соусы":
                itemLocator = firstSauce;
                break;
            case "Начинки":
                itemLocator = firstFilling;
                break;
            default:
                return false;
        }

        try {
            wait.until(ExpectedConditions.elementToBeClickable(itemLocator));

            WebElement item = driver.findElement(itemLocator);

            return true;
        } catch (Exception e) {
            System.out.println("Error checking section " + sectionName + ": " + e.getMessage());
            return false;
        }
    }
}
