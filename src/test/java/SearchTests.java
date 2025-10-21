import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
public class SearchTests {
    @Test
    void successfulSearchTest() {
        open("https://school.qa.guru/cms/system/login?required=true");
        $("[name=email]").setValue("Chel.cska11@gmail.com");
        $("[name=password]").setValue("cod1-guru");
        $("[id=xdgetr4464_1_1]").click();
    }
}
