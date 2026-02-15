package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PersonalAccountPage extends BasePage{

    private final By constructorButton = By.xpath(".//p[text()='Конструктор']/..");
    private final By burgerLogo = By.className("AppHeader_header__logo__2D0X2");
    private final By logoutButton = By.cssSelector(".Account_button__14Yp3.text.text_type_main-medium.text_color_inactive");

    public PersonalAccountPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isPersonalAccountPageLoaded() {
        return isElementVisible(logoutButton);
    }

    public boolean isLogoutButtonDisplayed() {
        return isElementVisible(logoutButton);
    }

    public void clickOnBurgerLogo() {
        clickOnButton(burgerLogo);
    }

    public void clickOnLogoutButton(){
        clickOnButton(logoutButton);
    }

    public void clickOnConstructorButton(){
        clickOnButton(constructorButton);
    }
}
