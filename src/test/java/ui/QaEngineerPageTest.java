package ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class QaEngineerPageTest {
    WebDriver driver ;
    private static final String BASE_URL = "https://career.astondev.ru/trainee/qa-engineer-java";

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
    public void openQaEngineerPageTest(){

        String actualTitle = driver.getTitle();

        assertEquals("Стажировка для QA инженеров Java — ASTON",actualTitle);

    }

    @Test
    public void buttonLeaveRequest(){

        driver.findElement(By.xpath("//button[normalize-space()='Оставить заявку']")).click();
        WebElement minorTitle = driver.findElement(By.xpath("//h3[text()='Персональная информация']"));

        assertEquals("Персональная информация ", minorTitle.getText());

    }
}
