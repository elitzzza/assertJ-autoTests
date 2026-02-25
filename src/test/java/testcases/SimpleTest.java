package testcases;

import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class SimpleTest {

    @DataProvider
    public Object[] getData() {
        return new String[]{
                "selenium",
                "selenide",
                "playwrig"
        };
    }

    @Test(dataProvider = "getData")
    public void stringTest(String input) {
        assertThat(input)
                .hasSize(8)
                .startsWith("se")
                .doesNotContain("abc")
                .containsOnlyOnce("i");

    }

    @Test(dataProvider = "getData")
    public void assertSoftly(String input) {
        SoftAssertions.assertSoftly(softAssertions -> {
            softAssertions.assertThat(input)
                    .hasSize(8)
                    .startsWith("se")
                    .doesNotContain("abc")
                    .containsOnlyOnce("i");
        });
    }

    @DataProvider
    public Object[] getDataForList() {
        return new Object[]{
                Arrays.asList("selenium", "selenide", "playwright")};
    }

    @Test(dataProvider = "getDataForList")
    public void listAssertion(List<String> input) {
        List<String> expected = Arrays.asList("selenium", "selenide");
        assertThat(input)
                .hasSize(3)
                .containsAll(expected)
                .doesNotContain("test")
                .allSatisfy(record -> assertThat(record.length()).isGreaterThan(5));
//        same as the one above
        input.forEach(record -> assertThat(record.length()).isGreaterThan(5));

    }


}
