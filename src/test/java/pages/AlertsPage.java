package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "promtButton")
    private WebElement promptButton;

    @FindBy(id = "promptResult")
    private WebElement promptResult;

    public AlertsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    @Step("Open alerts page")
    public AlertsPage openPage() {
        driver.get("https://demoqa.com/alerts");
        return this;
    }

    @Step("Click prompt button")
    public AlertsPage clickPromptButton() {
        wait.until(ExpectedConditions.elementToBeClickable(promptButton)).click();
        return this;
    }

    @Step("Handle prompt alert - enter text: {text} and accept")
    public AlertsPage handlePromptAlert(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        return this;
    }

    @Step("Get prompt result text")
    public String getPromptResult() {
        return wait.until(ExpectedConditions.visibilityOf(promptResult)).getText();
    }
}
