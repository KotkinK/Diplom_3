import io.qameta.allure.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObject.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты навигации по разделам конструктора")
public class ConstructorNavigationTests extends BaseTest {

    private HomePage homePage;

    @BeforeEach
    @Description("Инициализация главной страницы")
    void setUp() {
        homePage = new HomePage(driver, wait);
    }

    @Test
    @DisplayName("Переход к разделу 'Булки' в конструкторе")
    @Description("Проверка, что при клике на кнопку 'Булки' происходит переход к соответствующему разделу")
    public void bunsButtonShouldLeadToBunsSection() {
        homePage.clickOnSauceButton();

        homePage.clickOnBunsButton();

        boolean isVisible = homePage.isFirstItemVisibleInSection("Булки");

        assertTrue(isVisible);
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы' в конструкторе")
    @Description("Проверка, что при клике на кнопку 'Соусы' происходит переход к соответствующему разделу")
    public void sauceButtonShouldLeadToSauceSection() {
        homePage.clickOnSauceButton();

        boolean isVisible = homePage.isFirstItemVisibleInSection("Соусы");

        assertTrue(isVisible);
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки' в конструкторе")
    @Description("Проверка, что при клике на кнопку 'Начинки' происходит переход к соответствующему разделу")
    public void fillingButtonShouldLeadToFillingSection() {
        homePage.clickOnFillingButton();

        boolean isVisible = homePage.isFirstItemVisibleInSection("Начинки");

        assertTrue(isVisible);
    }
}