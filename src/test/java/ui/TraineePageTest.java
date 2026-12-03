package ui;


import MotionQA.pageObjects.TraineePage;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;


public class TraineePageTest extends BaseTest {



    @Test
    public void openTraineePageTest(){
        TraineePage traineePage = new TraineePage(driver);
        traineePage.open();

        String actualTitle = traineePage.getTitle();

        assertEquals("Стажировка в ИТ компании ASTON",actualTitle);

    }

}



