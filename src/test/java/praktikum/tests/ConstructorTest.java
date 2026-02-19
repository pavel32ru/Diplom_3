package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Before
    public void openMainPage() {
        mainPage.open();
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void testBunSection() {
        mainPage.clickSauceTab();
        mainPage.clickBunTab();
        assertTrue("Раздел булок не активен", mainPage.isBunTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void testSauceSection() {
        mainPage.clickSauceTab();
        assertTrue("Раздел соусов не активен", mainPage.isSauceTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void testFillingSection() {
        mainPage.clickFillingTab();
        assertTrue("Раздел начинок не активен", mainPage.isFillingTabActive());
    }
}