package MotionQA.pageObjects;

import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;
    protected static final String BASE_URL = "https://career.astondev.ru/";


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
