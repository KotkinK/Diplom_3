import io.qameta.allure.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObject.ForgotPasswordPage;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.RegistrationPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты перехода на страницу входа")
public class LoginPageNavigationTests extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private ForgotPasswordPage forgotPasswordPage;

    @BeforeEach
    @Description("Инициализация главной страницы")
    void setUp() {
        homePage = new HomePage(driver, wait);
    }

    @Test
    @DisplayName("Переход на страницу входа по кнопке 'Войти в аккаунт' на главной")
    @Description("Проверка, что при клике на кнопку 'Войти в аккаунт' открывается страница входа")
    public void loginPageAccessViaMainPageButton() {
        homePage.clickOnLoginButton();

        loginPage = new LoginPage(driver, wait);
        assertTrue(loginPage.isLoginPageLoaded());
    }

    @Test
    @DisplayName("Переход на страницу входа через кнопку 'Личный кабинет' на главной")
    @Description("Проверка, что при клике на кнопку 'Личный кабинет' для неавторизованного пользователя открывается страница входа")
    public void loginPageAccessViaPersonalAccountButton() {
        homePage.clickOnPersonalAccountButton();

        loginPage = new LoginPage(driver, wait);
        assertTrue(loginPage.isLoginPageLoaded());
    }

    @Test
    @DisplayName("Переход на страницу входа через ссылку 'Войти' в форме регистрации")
    @Description("Проверка, что при клике на ссылку 'Войти' со страницы регистрации открывается страница входа")
    public void loginPageAccessViaRegistrationFormLink() {
        homePage.clickOnLoginButton();
        loginPage = new LoginPage(driver, wait);
        loginPage.clickOnRegistrationLink();

        registrationPage = new RegistrationPage(driver, wait);
        registrationPage.clickOnLoginLink();

        loginPage = new LoginPage(driver, wait);
        assertTrue(loginPage.isLoginPageLoaded());
    }

    @Test
    @DisplayName("Переход на страницу входа через ссылку 'Войти' в форме восстановления пароля")
    @Description("Проверка, что при клике на ссылку 'Войти' со страницы восстановления пароля открывается страница входа")
    public void loginPageAccessViaForgotPasswordFormLink() {
        homePage.clickOnLoginButton();
        loginPage = new LoginPage(driver, wait);
        loginPage.clickOnForgotPasswordLink();

        forgotPasswordPage = new ForgotPasswordPage(driver, wait);
        forgotPasswordPage.clickOnLoginLink();

        loginPage = new LoginPage(driver, wait);
        assertTrue(loginPage.isLoginPageLoaded());
    }
}