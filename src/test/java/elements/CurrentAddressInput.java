package elements;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CurrentAddressInput {
    SelenideElement input = $(By.id("currentAddress"));
    public void input(String value){
        input.setValue(value);
    }

    public void checkAddress(String value) {
        String actualValue = input.getValue();
        assertEquals(actualValue, value);
    }
}
