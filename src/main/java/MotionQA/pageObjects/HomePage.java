package MotionQA.pageObjects;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;
    protected static final String BASE_URL = "https://career.astondev.ru/";


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open homepage")
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Get title")
    public String getTitle() {
        return driver.getTitle();
    }
}
