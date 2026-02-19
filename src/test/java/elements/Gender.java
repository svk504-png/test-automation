package elements;

import com.codeborne.selenide.SelenideElement;

import org.openqa.selenium.By;


import javax.swing.*;
import java.awt.*;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Gender {
    SelenideElement maleGender = $(By.xpath("//input[@id='gender-radio-1']/../label"));
    SelenideElement femaleGender = $(By.xpath("g//input[@id='gender-radio-2']/../label"));
    SelenideElement otherGender = $(By.xpath("//input[@id='gender-radio-3']/../label"));

    public void clickMale() {
        maleGender.click();
    }

    public void clickFemale() {
        femaleGender.click();
    }

    public void clickOther() {
        otherGender.click();
    }
}
