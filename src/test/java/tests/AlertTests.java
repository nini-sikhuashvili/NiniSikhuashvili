package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Epic("Alert Automation")
@Feature("JavaScript Alerts")
public class AlertTests extends BaseTest {

    @Test
    @Story("Handle prompt alert with text input")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test handles JavaScript prompt alert by entering text and verifying result")
    public void testAlertWithTextbox() {
        String myName = "Nini Sikhuashvili";

        AlertsPage alertsPage = new AlertsPage(driver, wait);

        String resultText = alertsPage
                .openPage()
                .clickAlertWithTextboxTab()
                .clickPromptAlertButton()
                .enterTextInAlert(myName)
                .acceptAlert()
                .getResultText();

        Assert.assertTrue(resultText.contains(myName),
                "Expected '" + myName + "' in result but got: " + resultText);
    }
}
