package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends BaseTest {

    @Test
    public void testFillAndSubmitForm() {
        driver.get("https://demoqa.com/automation-practice-form");

        String firstName = "Nini";
        String lastName = "Sikhuashvili";
        String email = "nini@example.com";
        String mobile = "1234567890";
        String currentAddress = "Tbilisi, Georgia";
        String subject = "Computer Science";

        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);

        driver.findElement(By.cssSelector("label[for='gender-radio-2']")).click();

        driver.findElement(By.id("userNumber")).sendKeys(mobile);

        WebElement dateInput = driver.findElement(By.id("dateOfBirthInput"));
        dateInput.click();
        WebElement monthSelect = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("react-datepicker__month-select")));
        new Select(monthSelect).selectByVisibleText("January");
        new Select(driver.findElement(By.className("react-datepicker__year-select"))).selectByVisibleText("2000");
        driver.findElement(By.cssSelector(".react-datepicker__day--015:not(.react-datepicker__day--outside-month)")).click();

        WebElement subjectInput = driver.findElement(By.id("subjectsInput"));
        subjectInput.sendKeys(subject);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".subjects-auto-complete__option"))).click();

        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-2']")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300)");

        driver.findElement(By.id("currentAddress")).sendKeys(currentAddress);

        WebElement stateDropdown = driver.findElement(By.id("state"));
        js.executeScript("arguments[0].scrollIntoView(true);", stateDropdown);
        stateDropdown.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#state .css-11unzgr div"))).click();

        driver.findElement(By.id("city")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#city .css-11unzgr div"))).click();

        WebElement submitBtn = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].click();", submitBtn);

        WebElement modalContent = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("modal-content")));

        String modalText = modalContent.getText();

        Assert.assertTrue(modalText.contains(firstName), "First name not found in confirmation");
        Assert.assertTrue(modalText.contains(lastName), "Last name not found in confirmation");
        Assert.assertTrue(modalText.contains(email), "Email not found in confirmation");
        Assert.assertTrue(modalText.contains(mobile), "Mobile not found in confirmation");
        Assert.assertTrue(modalText.contains("Female"), "Gender not found in confirmation");
        Assert.assertTrue(modalText.contains(subject), "Subject not found in confirmation");
        Assert.assertTrue(modalText.contains(currentAddress), "Address not found in confirmation");
    }
}
