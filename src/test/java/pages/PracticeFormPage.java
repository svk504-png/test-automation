package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.selector.ByText;
import elements.*;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import javax.swing.*;
import javax.swing.plaf.basic.BasicBorders;
import java.io.File;
import java.net.URISyntaxException;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class PracticeFormPage {
    private static final String BASE_URL = "https://demoqa.com/";
    private static final String NAME_VALUE = "ЛЕВ";
    private static final String LASTNAME_VALUE = "БЫСТРОВ";
    private static final String EMAIL = "lev@mail.ru";
    private static final String MOBILE = "7902288988";
    private static final String SUBJECTS = "ЛОГИСТИКА";
    private static final String CURRENTADDRESS = "13, Masjid Moth Part 2, Lsc, Greater Kailash";
    private static final String STATEANDCITY = "Rajasthan Jaipur";
    private static final String BIRTHDATE = "15 March,2001";
    private static final String PICTURENAME = "Верблюд.jpg";
    private static final String FILE_URL = "C:/Users/s.shlyandina/Projects/Megaproject/src/test/resources/";
    private static final String GENDER = "Male";
    private static final String HOBBIES = "Music, Sports";
    private SelenideElement formsButton = $(byText("Forms"));
    private SelenideElement practiceFormButton = $(byText("Practice Form"));

    private NameInput name = new NameInput();
    private LastNameInput lastNameInput = new LastNameInput();
    private EmailInput email = new EmailInput();
    private Gender gender = new Gender();
    private MobileInput mobile = new MobileInput();
    private BirthDateInput birthdate = new BirthDateInput();
    private SubjectsInput subjects = new SubjectsInput();
    private Hobbies hobbies = new Hobbies();
    private Picture picture = new Picture();
    File file = new File("src/test/resources/Верблюд.jpg");
    String absolutePath = file.getAbsolutePath();
    private CurrentAddressInput address = new CurrentAddressInput();
    private StateAndCityInput stateAndCity = new StateAndCityInput();
    private SubmitButton submit = new SubmitButton();
    private ModalDialog modalDialog = new ModalDialog();


    @Step("Открыть главную страницу")
    public PracticeFormPage openSite() {
        Selenide.open(BASE_URL);
        WebDriverRunner.getWebDriver().manage().window().maximize();
        System.out.println("Открыта страница " + BASE_URL);
        return this;
    }

    @Step("Нажать раздел Forms")
    public void clickForms() {
        formsButton.scrollTo().click();
        System.out.println("Найден и выбран раздел Forms");
    }

    @Step("Нажать раздел Practice Form")
    public void clickPracticeForm() {
        practiceFormButton.scrollTo().click();
        System.out.println("Найден и выбран подраздел Practice Form");
    }

    @Step("Заполнить значение Имени")
    public void inputName() {
        name.input(NAME_VALUE);
        System.out.println("Заполнено имя " + NAME_VALUE);
    }

    @Step("Заполнить значение Фамилии")
    public void inputLastname() {
        lastNameInput.input(LASTNAME_VALUE);
        System.out.println("Заполнена фамилия " + LASTNAME_VALUE);
    }

    @Step("Заполнить email")
    public void inputEmail() {
        email.input(EMAIL);
        System.out.println("Заполнен адрес электронной почты " + EMAIL);
    }

    @Step("Выбрать пол - мужской")
    public void clickMale() {
        gender.clickMale();
        System.out.println("Выбран пол " + gender);
    }

    @Step("Заполнить номер мобильного телефона")
    public void inputMobile() {
        mobile.input(MOBILE);
        System.out.println("Заполнен номер мобильного телефона " + MOBILE);
    }

    @Step("Заполнить Дату рождения")
    public void setBirthdate() {
        birthdate.input(2001, 3, 15);
        System.out.println("Заполнена дата рождения " + birthdate);
    }

    @Step("Заполнить название изучаемого предмета")
    public void inputSubjects() {
        subjects.input(SUBJECTS);
        System.out.println("Заполнено название изучаемого предмета " + SUBJECTS);
    }

    @Step("Выбрать Хобби")
    public void clickHobbies() {
        hobbies.clickMusic();
        hobbies.clickSports();
        System.out.println("Отмечены хобби " + hobbies);
    }

    @Step("Загрузить картинку")
    public void downloadPicture() {
        WebElement fileInput = picture.insertPicture;
        fileInput.sendKeys(absolutePath);
        System.out.println("Загружено фото студента " + picture.insertPicture.isDisplayed());
    }

    @Step("Заполнить адрес студента")
    public void inputAddress() {
        address.input(CURRENTADDRESS);
        System.out.println("Заполнен адрес " + CURRENTADDRESS);
    }

    @Step("Заполнить штат и город")
    public void clickStateAndCity() {
        stateAndCity.clickStateAndCity("Rajasthan", "Jaipur");
        System.out.println("Выбран штат " + "Rajasthan " + "и выбран город " + "Jaipur");
    }

    @Step("Нажать кнопку Submit")
    public void clickSubmit() {
        submit.click();
        System.out.println("Нажата кнопка " + submit);
    }

    @Step("Проверить, что имя введено")
    public void checkInputName() {
        name.checkInput(NAME_VALUE);
    }

    @Step("Проверить, что фамилия введена")
    public void checkInputLastName() {
        lastNameInput.checkInput(LASTNAME_VALUE);
    }

    @Step("Проверить, что заполнен адрес электронной почты")
    public void checkInputEmale() {
        email.checkInput(EMAIL);
    }


    @Step("Проверить, что заполнен номер мобильного телефона")
    public void checkInputMobile() {
        mobile.checkInput(MOBILE);
    }

    @Step("Проверить, что заполнена дата рождения")
    public void checkInputBirthdate() {
        birthdate.checkBirthdate(BIRTHDATE);
    }

    @Step("Проверить, что заполнен предмет")
    public void checkInputSubjects() {
        subjects.checkSubjects(SUBJECTS);
    }

    @Step("Проверить, что выбраны хобби")
    public void checkInputHobbies() {
        hobbies.checkHobbies("Music");
        hobbies.checkHobbies("Sports");
    }

    @Step("Проверить, что загружено фото")
    public void checkInputPicture() {
        picture.checkPicture(file.getAbsolutePath());
    }

    @Step("Проверить, что заполнен адрес")
    public void checkInputAddress() {
        address.checkAddress(CURRENTADDRESS);
    }

    @Step("Проверить, что заполнен штат")
    public void checkInputState() {
        stateAndCity.checkState(STATEANDCITY);
    }

    @Step("Проверить, что не открылось модальное окно")
    public void checkDialogIsNotOpened() {
        modalDialog.checkIsNotOpened();
    }

    @Step("Проверить, что открылось модальное окно")
    public void checkDialogIsOpened() {
        modalDialog.checkIsOpened();
    }

    @Step("Проверить обязательные данные в  модальном окне")
    public void checkModalDialogRequiredData() {
        modalDialog.checkStudentName(NAME_VALUE + " " + LASTNAME_VALUE);
        modalDialog.checkStudentGender(GENDER);
        modalDialog.checkMobile(MOBILE);
        modalDialog.checkBirthDate(BIRTHDATE);
    }

    @Step("Проверить, что все поля заполнены")
    public void checkModalDialogAllFields() {
        modalDialog.checkStudentName(NAME_VALUE + " " + LASTNAME_VALUE);
        modalDialog.checkStudentEmail(EMAIL);
        modalDialog.checkStudentGender(GENDER);
        modalDialog.checkMobile(MOBILE);
        modalDialog.checkBirthDate(BIRTHDATE);
        modalDialog.checkSubjects(SUBJECTS);
        modalDialog.checkHobbies(HOBBIES);
        modalDialog.checkPicture(PICTURENAME);
        modalDialog.checkAddress(CURRENTADDRESS);
        modalDialog.checkStateAndCity(STATEANDCITY);
    }
}

