import client.UserApiClient;
import dto.UserDTO;
import factory.WebDriverFactory;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.HomePage;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected UserApiClient userApiClient;
    protected UserDTO testUser;
    protected String accessToken;

    @BeforeEach
    @Description("Настройка тестового окружения: инициализация драйвера, ожидания и API клиента")
    void setUpBase() {
        String browser = System.getProperty("browser", "chrome");

        driver = WebDriverFactory.createDriver(browser);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        userApiClient = new UserApiClient();

        driver.get(HomePage.MAIN_URL);
        driver.manage().window().maximize();
    }

    @AfterEach
    @Description("Очистка тестового окружения: удаление пользователя и закрытие драйвера")
    void tearDownBase() {
        if (accessToken != null && !accessToken.isEmpty()) {
            Response response = userApiClient.deleteUser(accessToken);
            System.out.println(response.statusCode());
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @Step("Генерация уникального email")
    protected String generateUniqEmail() {
        return "test_" + System.currentTimeMillis() + "@example.com";
    }

}
