package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends HomePage {

    private final By loginHeader = By.xpath(".//h2[text()='Вход']");

    private final By emailInputField = By.name("name");
    private final By passwordInputField = By.name("Пароль");
    private final By loginButton = By.cssSelector(".button_button__33qZ0.button_button_type_primary__1O7Bx.button_button_size_medium__3zxIa");
    private final By registrationLink = By.linkText("Зарегистрироваться");
    private final By forgotPasswordLink = By.linkText("Восстановить пароль");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void inputInEmailInputField(String email){
        typeInField(emailInputField, email);
    }

    public void inputInPasswordInputField(String password){
        typeInField(passwordInputField, password);
    }

    public void clickOnLoginButton(){
        clickOnButton(loginButton);
    }

    public void clickOnRegistrationLink(){
        clickOnButton(registrationLink);
    }

    public void clickOnForgotPasswordLink(){
        clickOnButton(forgotPasswordLink);
    }

    public boolean isLoginPageLoaded() {
        return isElementVisible(loginHeader);
    }

    public void waitUntilLoginPageLoaded(){
        wait.until(ExpectedConditions.elementToBeClickable(emailInputField));
    }
}
