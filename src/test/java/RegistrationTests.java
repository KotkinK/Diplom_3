import dto.UserDTO;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.PersonalAccountPage;
import pageObject.RegistrationPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты регистрации пользователя")
public class RegistrationTests extends BaseTest {

    private RegistrationPage registrationPage;
    private HomePage homePage;
    private LoginPage loginPage;
    private PersonalAccountPage personalAccountPage;

    @BeforeEach
    void setUpRegistration() {
        homePage = new HomePage(driver, wait);

        homePage.clickOnLoginButton();
        loginPage = new LoginPage(driver, wait);
        loginPage.clickOnRegistrationLink();

        registrationPage = new RegistrationPage(driver, wait);
    }

    @Test
    @DisplayName("Успешная регистрация с валидным паролем (от 6 символов)")
    @Description("После успешной регистрации есть доступ к личному кабинету")
    public void successfulRegistration() {
        String email = generateUniqEmail();
        String name = "TestUser";
        String validPassword = "testPass123";

        registrationPage.inputInNameInputField(name);
        registrationPage.inputInEmailInputField(email);
        registrationPage.inputInPasswordInputField(validPassword);
        registrationPage.clickOnRegistrationButton();


        loginPage = new LoginPage(driver, wait);

        loginPage.waitUntilLoginPageLoaded();

        loginPage.inputInEmailInputField(email);
        loginPage.inputInPasswordInputField(validPassword);
        loginPage.clickOnLoginButton();

        UserDTO user = new UserDTO(email, validPassword, name);
        Response loginResponse = userApiClient.loginUser(user);
        accessToken = userApiClient.extractToken(loginResponse);

        homePage = new HomePage(driver, wait);

        homePage.clickOnPersonalAccountButton();

        personalAccountPage = new PersonalAccountPage(driver, wait);
        assertTrue(personalAccountPage.isPersonalAccountPageLoaded());
    }

    @Test
    @DisplayName("Ошибка при регистрации с невалидным паролем (меньше 6 символов)")
    @Description("Проверка отображения ошибки при регистрации с паролем менее 6 символов")
    public void registrationWithInvalidPasswordShowsErrorMessage() {
        String email = generateUniqEmail();
        String name = "TestUser";
        String invalidPassword = "12345";

        registrationPage.inputInNameInputField(name);
        registrationPage.inputInEmailInputField(email);
        registrationPage.inputInPasswordInputField(invalidPassword);
        registrationPage.clickOnRegistrationButton();

        assertTrue(registrationPage.isIncorrectPasswordMessageDisplayed());

        assertTrue(registrationPage.isRegistrationPageLoaded());

    }
}