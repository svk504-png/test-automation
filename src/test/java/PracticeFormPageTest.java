import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Issue;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import org.junit.jupiter.api.Test;
import pages.PracticeFormPage;

import java.net.URISyntaxException;
import java.time.Month;
import java.time.Year;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;


public class PracticeFormPageTest {
    private PracticeFormPage page = new PracticeFormPage();
    private SelenideElement formsButton = $(byText("Forms"));
    private SelenideElement practiceFormButton = $(byText("Practice Form"));

    @Test
    public void when_allFieldsEmpty_should_modalDialogNotOpen() {
        page.openSite();
        page.clickForms();
        page.clickPracticeForm();
        page.clickSubmit();
        page.checkDialogIsNotOpened();
    }

    @Test
    public void when_RequiredFieldsSet_should_openModalDialog() {
        page.openSite();
        page.clickForms();
        page.clickPracticeForm();
        page.inputName();
        page.inputLastname();
        page.clickMale();
        page.inputMobile();
        page.setBirthdate();
        page.clickSubmit();
        page.checkDialogIsOpened();
        page.checkModalDialogRequiredData();
    }

    @Test
    public void when_AllFieldsSet() {
        page.openSite();
        page.clickForms();
        page.clickPracticeForm();
        page.inputName();
        page.inputLastname();
        page.inputEmail();
        page.clickMale();
        page.inputMobile();
        page.setBirthdate();
        page.inputSubjects();
        page.clickHobbies();
        page.downloadPicture();
        page.inputAddress();
        page.clickStateAndCity();
        page.clickSubmit();
        page.checkDialogIsOpened();
        page.checkModalDialogAllFields();
    }
}
