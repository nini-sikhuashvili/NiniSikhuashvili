package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(linkText = "Alert with Textbox")
    private WebElement alertWithTextboxTab;

    @FindBy(css = "button.btn-info[onclick='alertbox()']")
    private WebElement promptAlertButton;

    @FindBy(id = "demo")
    private WebElement resultText;

    public AlertsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    @Step("Open alerts page")
    public AlertsPage openPage() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
        return this;
    }

    @Step("Click on Alert with Textbox tab")
    public AlertsPage clickAlertWithTextboxTab() {
        alertWithTextboxTab.click();
        return this;
    }

    @Step("Click prompt alert button")
    public AlertsPage clickPromptAlertButton() {
        wait.until(ExpectedConditions.visibilityOf(promptAlertButton)).click();
        return this;
    }

    @Step("Enter text in alert: {text}")
    public AlertsPage enterTextInAlert(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        return this;
    }

    @Step("Accept alert")
    public AlertsPage acceptAlert() {
        driver.switchTo().alert().accept();
        return this;
    }

    @Step("Get result text")
    public String getResultText() {
        return wait.until(ExpectedConditions.visibilityOf(resultText)).getText();
    }
}
