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

@DisplayName("Тесты навигации в Личный кабинет")
public class PersonalAccountNavigationTests extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeEach
    @Description("Инициализация главной страницы")
    void setUp() {
        homePage = new HomePage(driver, wait);
    }

    @Test
    @DisplayName("Переход в Личный кабинет для неавторизованного пользователя")
    @Description("Проверка, что для неавторизованного пользователя клик на 'Личный кабинет' ведет на страницу входа")
    public void unauthorizedUserShouldNotHaveAccessToPersonalAccount() {
        homePage.clickOnPersonalAccountButton();

        LoginPage loginPage = new LoginPage(driver, wait);
        assertTrue(loginPage.isLoginPageLoaded());
    }

    @Test
    @DisplayName("Переход в Личный кабинет для авторизованного пользователя")
    @Description("Проверка, что для авторизованного пользователя клик на 'Личный кабинет' ведет в профиль")
    public void authorizedUserShouldAccessToPersonalAccountViaPersonalAccountButton() {
        createAndLoginUser();

        homePage.clickOnPersonalAccountButton();

        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver, wait);
        assertTrue(personalAccountPage.isPersonalAccountPageLoaded());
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