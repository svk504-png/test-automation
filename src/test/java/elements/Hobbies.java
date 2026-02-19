package elements;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import javax.swing.*;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Hobbies {
    SelenideElement inputSports = $(By.xpath("//input[@id='hobbies-checkbox-1']/../label"));
    SelenideElement inputReading = $(By.xpath("//input[@id='hobbies-checkbox-2']/../label"));
    SelenideElement inputMusic = $(By.xpath("//input[@id='hobbies-checkbox-3']/../label"));

    public void clickSports() {
        inputSports.click();
    }

    public void clickReading() {
        inputReading.click();
    }

    public void clickMusic(){
        inputMusic.click();
    }

    public void checkHobbies(String value) {
        String actualValueMusic = inputMusic.getValue();
        String actualValueSports = inputSports.getValue();
        assertEquals(actualValueMusic, value);
        assertEquals(actualValueSports, value);
    }
}
