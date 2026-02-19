package elements;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Selenide.$;

public class SubmitButton {
    SelenideElement button = $(By.id("submit"));

    public void click(){
        button.scrollIntoView(true).click();
    }
}
