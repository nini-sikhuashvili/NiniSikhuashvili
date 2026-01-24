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
import pages.PracticeFormPage;

@Epic("Form Automation")
@Feature("Practice Form")
public class FormTests extends BaseTest {

    @Test
    @Story("Fill and submit registration form")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test fills out the practice form and verifies submission confirmation")
    public void testFillAndSubmitForm() {
        String firstName = "Nini";
        String lastName = "Sikhuashvili";
        String email = "nini@example.com";
        String mobile = "1234567890";
        String currentAddress = "Tbilisi, Georgia";
        String subject = "Computer Science";

        PracticeFormPage formPage = new PracticeFormPage(driver, wait);

        String modalText = formPage
                .openPage()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterEmail(email)
                .selectFemaleGender()
                .enterMobile(mobile)
                .selectDateOfBirth("15", "January", "2000")
                .enterSubject(subject)
                .selectReadingHobby()
                .enterCurrentAddress(currentAddress)
                .selectStateAndCity()
                .clickSubmit()
                .getModalText();

        Assert.assertTrue(modalText.contains(firstName), "First name not found");
        Assert.assertTrue(modalText.contains(lastName), "Last name not found");
        Assert.assertTrue(modalText.contains(email), "Email not found");
        Assert.assertTrue(modalText.contains(mobile), "Mobile not found");
        Assert.assertTrue(modalText.contains("Female"), "Gender not found");
        Assert.assertTrue(modalText.contains(subject), "Subject not found");
        Assert.assertTrue(modalText.contains(currentAddress), "Address not found");
    }
}
