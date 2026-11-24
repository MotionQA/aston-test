package ui;

import MotionQA.pageObjects.HomePage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomePageTest extends BaseTest {


    @Test
    public void openHomePageTest(){
        HomePage homePage = new HomePage(driver);
        homePage.open();

        String actualTitle = homePage.getTitle();

        assertEquals("Карьера в интернациональной ИТ-компании — ASTON",actualTitle);

    }
}
