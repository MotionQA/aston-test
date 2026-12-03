package MotionQA.pageObjects;

import org.openqa.selenium.WebDriver;

public class QaEngineerPage {
    WebDriver driver ;
    private static final String BASE_URL = "https://career.astondev.ru/trainee/qa-engineer-java";

    public QaEngineerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
