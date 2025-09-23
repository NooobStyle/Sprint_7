import io.qameta.allure.Step;
import io.restassured.response.Response;

import static org.hamcrest.CoreMatchers.equalTo;

public class CreateCourierSteps {

    @Step("Assert POST /api/v1/courier response")
    public static <T> void createUserAssert(Response response, String jsonKey, T jsonValue, int expectedStatus){
        response.then().assertThat()
                .body(jsonKey, equalTo(jsonValue))
                .and()
                .statusCode(expectedStatus);
    }

}
