package elements;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StateAndCityInput {
    SelenideElement inputState = $(By.xpath("//div[@id='state']//input"));
    String inputStateTmp = "//div[text()='%s']";

    SelenideElement inputCity = $(By.xpath("//div[@id='city']//input"));
    String inputCityTmp = "//div[text()='%s']";

    public void clickStateAndCity(String state, String city) {
        inputState.setValue(state);
        inputState.pressEnter();

        inputCity.setValue(city);
        inputCity.pressEnter();
    }

    public void checkState(String value) {
        String actualValue = inputState.getValue();
        assertEquals(actualValue, value);
    }
    public void checkCity(String value) {
        String actualValue = inputCity.getValue();
        assertEquals(actualValue, value);
    }
}
