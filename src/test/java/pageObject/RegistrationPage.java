package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage extends BasePage{

    private final By registrationHeader = By.xpath(".//h2[text()='Регистрация']");

    private final By nameInputField = By.xpath(".//label[text()='Имя']/following-sibling::input");
    private final By emailInputField = By.xpath(".//label[text()='Email']/following-sibling::input");
    private final By passwordInputField = By.name("Пароль");
    private final By registrationButton = By.cssSelector(".button_button__33qZ0.button_button_type_primary__1O7Bx.button_button_size_medium__3zxIa");
    private final By loginLink = By.linkText("Войти");

    private final By incorrectPasswordMessage = By.cssSelector(".input__error.text_type_main-default");

    public RegistrationPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void inputInEmailInputField(String email){
        typeInField(emailInputField, email);
    }

    public void inputInPasswordInputField(String password){
        typeInField(passwordInputField, password);
    }

    public void inputInNameInputField(String name){
        typeInField(nameInputField, name);
    }

    public void clickOnRegistrationButton(){
        clickOnButton(registrationButton);
    }

    public void clickOnLoginLink(){
        clickOnButton(loginLink);
    }

    public boolean isRegistrationPageLoaded() {
        return isElementVisible(registrationHeader);
    }

    public boolean isIncorrectPasswordMessageDisplayed() {
        return isElementVisible(incorrectPasswordMessage);
    }
}
