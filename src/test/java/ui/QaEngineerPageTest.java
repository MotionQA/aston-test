package ui;


import MotionQA.pageObjects.QaEngineerPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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


        WebElement minorTitle = driver.findElement(By.xpath("//h3[text()='Персональная информация']"));

        assertEquals("Персональная информация", minorTitle.getText());

    }
}
