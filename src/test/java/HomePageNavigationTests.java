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

@DisplayName("Тесты навигации на главную страницу для авторизованного пользователя")
public class HomePageNavigationTests extends BaseTest {

    private HomePage homePage;
    private PersonalAccountPage personalAccountPage;
    private LoginPage loginPage;

    @BeforeEach
    @Description("Инициализация главной страницы, создание пользователя и авторизация")
    void setUp() {
        homePage = new HomePage(driver, wait);

        createAndLoginUser();
    }

    @Test
    @DisplayName("Переход по клику на 'Конструктор' со страницы личного кабинета на главную")
    @Description("Проверка, что при клике на кнопку 'Конструктор' в личном кабинете происходит переход на главную страницу")
    public void constructorButtonLeadsFromPersonalAccountToHomePage() {
        homePage.clickOnPersonalAccountButton();

        personalAccountPage = new PersonalAccountPage(driver, wait);
        assertTrue(personalAccountPage.isPersonalAccountPageLoaded());

        personalAccountPage.clickOnConstructorButton();

        assertTrue(homePage.isHomePageLoaded());
    }

    @Test
    @DisplayName("Переход по клику на логотип со страницы личного кабинета на главную")
    @Description("Проверка, что при клике на логотип в личном кабинете происходит переход на главную страницу")
    public void logoButtonLeadsFromPersonalAccountToHomePage() {
        homePage.clickOnPersonalAccountButton();

        personalAccountPage = new PersonalAccountPage(driver, wait);
        assertTrue(personalAccountPage.isPersonalAccountPageLoaded());

        personalAccountPage.clickOnBurgerLogo();

        assertTrue(homePage.isHomePageLoaded());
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