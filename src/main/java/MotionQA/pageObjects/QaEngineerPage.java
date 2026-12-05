package MotionQA.pageObjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QaEngineerPage {
    WebDriver driver ;
    WebDriverWait wait;
    private static final String BASE_URL = "https://career.astondev.ru/trainee/qa-engineer-java";

    public QaEngineerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open QA engineer page")
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Get title")
    public String getTitle() {
        return driver.getTitle();
    }



    private final By leaveRequestButton = By.xpath("//button[normalize-space()='Оставить заявку']");
    private final By minorTitle = By.xpath("//h3[text()='Персональная информация']");

    @Step("Click leave request")
    public void clickLeaveRequest() {

        wait.until(ExpectedConditions.elementToBeClickable(leaveRequestButton)).click();
    }

    @Step("Get minor title")
    public String getMinorTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(minorTitle)).getText();
    }
}
