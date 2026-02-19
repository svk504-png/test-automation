package elements;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.*;

public class ModalDialog {
    SelenideElement dialog = $(By.xpath("//div[contains(@class,'modal-content')]"));
    SelenideElement studentNameValue = $(By.xpath("//td[text()='Student Name']/../td[2]"));
    SelenideElement studentEmailValue = $(By.xpath("//td[text()='Student Email']/../td[2]"));
    SelenideElement studentGenderValue = $(By.xpath("//td[text()='Gender']/../td[2]"));
    SelenideElement studentMobileValue = $(By.xpath("//td[text()='Mobile']/../td[2]"));
    SelenideElement studentBirthDateValue = $(By.xpath("//td[text()='Date of Birth']/../td[2]"));
    SelenideElement studentSubjectsValue = $(By.xpath("//td[text()='Subjects']/../td[2]"));
    SelenideElement studentHobbiesValue = $(By.xpath("//td[text()='Hobbies']/../td[2]"));
    SelenideElement studentPictureValue = $(By.xpath("//td[text()='Picture']/../td[2]"));
    SelenideElement studentAddressValue = $(By.xpath("//td[text()='Address']/../td[2]"));
    SelenideElement studentStateAndCityValue = $(By.xpath("//td[text()='State and City']/../td[2]"));

    public void checkIsOpened() {
        assertTrue(dialog.isDisplayed());
    }

    public void checkIsNotOpened() {
        assertFalse(dialog.isDisplayed());
    }

    public void checkStudentName(String studentName) {
        assertEquals(studentName, studentNameValue.getText());
    }

    public void checkStudentEmail(String studentEmail) {
        assertEquals(studentEmail, studentEmailValue.getText());
    }

    public void checkStudentGender(String studentGender) {
        assertEquals(studentGender, studentGenderValue.getText());
    }

    public void checkMobile(String studentMobile) {
        assertEquals(studentMobile, studentMobileValue.getText());
    }

    public void checkBirthDate(String studentBirthDate) {
        assertEquals(studentBirthDate, studentBirthDateValue.getText());
    }
    public void checkSubjects(String studentSubjects) {
        assertEquals(studentSubjects, studentSubjectsValue.getText());
    }
    public void checkHobbies(String studentHobbies) {
        assertEquals(studentHobbies, studentHobbiesValue.getText());
    }
    public void checkPicture(String studentPicture) {
        assertEquals(studentPicture, studentPictureValue.getText());
    }
    public void checkAddress(String studentAddress) {
        assertEquals(studentAddress, studentAddressValue.getText());
    }
    public void checkStateAndCity(String studentStateAndCity) {
        assertEquals(studentStateAndCity, studentStateAndCityValue.getText());
    }
}

