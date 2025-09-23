import io.qameta.allure.Step;
import io.restassured.response.Response;

import static org.hamcrest.CoreMatchers.notNullValue;

public class CreateOrderSteps {

    @Step("Assert POST /api/v1/orders response")
    public static void orderCreationAssert(Response response, int expectedResult){
        response.then().assertThat().body("track", notNullValue())
                .and()
                .statusCode(expectedResult);
    }

}
