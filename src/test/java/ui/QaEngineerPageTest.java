package ui;


import MotionQA.pageObjects.QaEngineerPage;
import org.junit.jupiter.api.Test;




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

        qaEngineerPage.clickLeaveRequest();

        assertEquals("Персональная информация", qaEngineerPage.getMinorTitle());


    }
}
