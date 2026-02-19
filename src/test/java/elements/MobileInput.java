package elements;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MobileInput {
    SelenideElement input =$(By.id("userNumber"));
    public void input (String value) {
        input.setValue(value);
    }

    public void checkInput(String value) {
        String actualValue = input.getValue();
        assertEquals(actualValue, value);
    }
}
