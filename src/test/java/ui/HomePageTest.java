package ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomePageTest {
    WebDriver driver ;
    private static final String BASE_URL = "https://career.astondev.ru/";

    @BeforeEach
    void setup(){
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.get(BASE_URL);


    }

    @AfterEach
    void tearDown(){
        driver.quit();
    }

    @Test
    public void openHomePageTest(){

        String actualTitle = driver.getTitle();

        assertEquals("Карьера в интернациональной ИТ-компании — ASTON",actualTitle);

    }
}
