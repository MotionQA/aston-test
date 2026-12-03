package ui;


import MotionQA.pageObjects.QaEngineerPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QaEngineerPageTest extends BaseTest {




    @Test
    public void openQaEngineerPageTest(){
        QaEngineerPage qaEngineerPage = new QaEngineerPage(driver);
        qaEngineerPage.open();


        String actualTitle = qaEngineerPage.getTitle();

        assertEquals("Стажировка для QA инженеров Java — ASTON", actualTitle);

    }

    @Test
    public void buttonLeaveRequest(){
        QaEngineerPage qaEngineerPage = new QaEngineerPage(driver);
        qaEngineerPage.open();


        driver.findElement(By.xpath("//button[normalize-space()='Оставить заявку']")).click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement minorTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h3[text()='Персональная информация']")));

        assertEquals("Персональная информация", minorTitle.getText());

    }
}
