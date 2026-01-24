package tests;

import base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {

    @Test
    public void testAlertWithTextbox() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        String myName = "Nini Sikhuashvili";

        driver.findElement(By.linkText("Alert with Textbox")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("button.btn-info[onclick='alertbox()']"))).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        alert.sendKeys(myName);
        alert.accept();

        String resultText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("demo"))).getText();

        Assert.assertTrue(resultText.contains(myName),
                "Expected name '" + myName + "' not found in result: " + resultText);
    }
}
