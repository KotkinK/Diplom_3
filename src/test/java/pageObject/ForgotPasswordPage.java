package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ForgotPasswordPage extends BasePage{

    private final By emailInputField = By.cssSelector(".input.pr-6.pl-6.input_type_text input_size_default");
    private final By recoveryButton = By.cssSelector(".button_button__33qZ0.button_button_type_primary__1O7Bx.button_button_size_medium__3zxIa");
    private final By loginLink = By.linkText("Войти");

    public ForgotPasswordPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void clickOnLoginLink(){
        clickOnButton(loginLink);
    }
}
