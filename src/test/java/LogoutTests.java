import dto.UserDTO;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.PersonalAccountPage;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

@DisplayName("Тест выхода из аккаунта")
public class LogoutTests extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private PersonalAccountPage personalAccountPage;

    @BeforeEach
    @Description("Инициализация главной страницы, создание пользователя и авторизация")
    void setUp() {
        homePage = new HomePage(driver, wait);

        createAndLoginUser();
    }

    @Test
    @DisplayName("Выход из аккаунта через кнопку 'Выход' в личном кабинете")
    @Description("Проверка, что после выхода из аккаунта личный кабинет становится недоступным")
    public void personalAccountShouldNotBeAccessibleWhenLogout() {
        homePage.clickOnPersonalAccountButton();
        personalAccountPage = new PersonalAccountPage(driver, wait);
        assertTrue(personalAccountPage.isPersonalAccountPageLoaded());

        personalAccountPage.clickOnLogoutButton();

        homePage.clickOnPersonalAccountButton();

        personalAccountPage = new PersonalAccountPage(driver, wait);
        assertFalse(personalAccountPage.isPersonalAccountPageLoaded());
    }

    @Step("Создание пользователя через API и авторизация через UI")
    private void createAndLoginUser() {
        String email = generateUniqEmail();
        String name = "TestUser";
        String password = "testPass123";

        UserDTO user = new UserDTO(email, password, name);
        Response response = userApiClient.createUser(user);
        accessToken = userApiClient.extractToken(response);

        homePage.clickOnLoginButton();
        loginPage = new LoginPage(driver, wait);
        loginPage.inputInEmailInputField(email);
        loginPage.inputInPasswordInputField(password);
        loginPage.clickOnLoginButton();

        homePage = new HomePage(driver, wait);
    }
}