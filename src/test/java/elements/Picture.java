package elements;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.conditions.Value;
import org.openqa.selenium.By;

import java.io.File;

import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class Picture {
    public SelenideElement insertPicture = $(By.id("uploadPicture"));

    public void checkPicture(String Value) {
        String actualValue = insertPicture.getValue();
        assertEquals(actualValue, Value);
    }
}
