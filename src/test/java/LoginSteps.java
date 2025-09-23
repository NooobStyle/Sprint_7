import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.hamcrest.Matcher;

public class LoginSteps {

    @Step("Assert POST /api/v1/courier/login response")
    static void assertResponse(Response response, int expectedStatus, String jsonKey, Matcher<?> matcher) {
        response.then()
                .assertThat()
                .body(jsonKey, matcher)
                .and()
                .statusCode(expectedStatus);
    }

}
