package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeFormPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "firstName")
    private WebElement firstNameInput;

    @FindBy(id = "lastName")
    private WebElement lastNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(css = "label[for='gender-radio-2']")
    private WebElement femaleGenderRadio;

    @FindBy(id = "userNumber")
    private WebElement mobileInput;

    @FindBy(id = "dateOfBirthInput")
    private WebElement dateOfBirthInput;

    @FindBy(className = "react-datepicker__month-select")
    private WebElement monthSelect;

    @FindBy(className = "react-datepicker__year-select")
    private WebElement yearSelect;

    @FindBy(id = "subjectsInput")
    private WebElement subjectsInput;

    @FindBy(css = "label[for='hobbies-checkbox-2']")
    private WebElement readingHobbyCheckbox;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "state")
    private WebElement stateDropdown;

    @FindBy(id = "city")
    private WebElement cityDropdown;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(className = "modal-content")
    private WebElement modalContent;

    public PracticeFormPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    @Step("Open practice form page")
    public PracticeFormPage openPage() {
        driver.get("https://demoqa.com/automation-practice-form");
        return this;
    }

    @Step("Enter first name: {firstName}")
    public PracticeFormPage enterFirstName(String firstName) {
        firstNameInput.sendKeys(firstName);
        return this;
    }

    @Step("Enter last name: {lastName}")
    public PracticeFormPage enterLastName(String lastName) {
        lastNameInput.sendKeys(lastName);
        return this;
    }

    @Step("Enter email: {email}")
    public PracticeFormPage enterEmail(String email) {
        emailInput.sendKeys(email);
        return this;
    }

    @Step("Select female gender")
    public PracticeFormPage selectFemaleGender() {
        femaleGenderRadio.click();
        return this;
    }

    @Step("Enter mobile number: {mobile}")
    public PracticeFormPage enterMobile(String mobile) {
        mobileInput.sendKeys(mobile);
        return this;
    }

    @Step("Select date of birth: {day}/{month}/{year}")
    public PracticeFormPage selectDateOfBirth(String day, String month, String year) {
        dateOfBirthInput.click();
        wait.until(ExpectedConditions.visibilityOf(monthSelect));
        new Select(monthSelect).selectByVisibleText(month);
        new Select(yearSelect).selectByVisibleText(year);
        driver.findElement(By.cssSelector(".react-datepicker__day--0" + day + ":not(.react-datepicker__day--outside-month)")).click();
        return this;
    }

    @Step("Enter subject: {subject}")
    public PracticeFormPage enterSubject(String subject) {
        subjectsInput.sendKeys(subject);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".subjects-auto-complete__option"))).click();
        return this;
    }

    @Step("Select reading hobby")
    public PracticeFormPage selectReadingHobby() {
        readingHobbyCheckbox.click();
        return this;
    }

    @Step("Enter current address: {address}")
    public PracticeFormPage enterCurrentAddress(String address) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300)");
        currentAddressInput.sendKeys(address);
        return this;
    }

    @Step("Select state and city")
    public PracticeFormPage selectStateAndCity() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", stateDropdown);

        stateDropdown.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#state .css-11unzgr div"))).click();

        cityDropdown.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#city .css-11unzgr div"))).click();
        return this;
    }

    @Step("Click submit button")
    public PracticeFormPage clickSubmit() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", submitButton);
        return this;
    }

    @Step("Get confirmation modal text")
    public String getModalText() {
        wait.until(ExpectedConditions.visibilityOf(modalContent));
        return modalContent.getText();
    }
}
