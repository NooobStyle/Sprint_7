import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import utils.BasicActions;

import static org.hamcrest.CoreMatchers.notNullValue;

public class CreateOrderTest {

    private static Object[][] provideJsonData() {
        return new Object[][]{
                {
                        "{\"firstName\": \"Ivan\", \"lastName\": \"Ivanov\", \"address\": \"Moscow\", \"metroStation\": 4, \"phone\": \"+7 111 111 11 11\", \"rentTime\": 5, \"deliveryDate\": \"2025-10-01\", \"comment\": \"Faster\", \"color\": [\"BLACK\"]}",
                        201
                },
                {
                        "{\"firstName\": \"Ivan\", \"lastName\": \"Ivanov\", \"address\": \"Moscow\", \"metroStation\": 4, \"phone\": \"+7 111 111 11 11\", \"rentTime\": 5, \"deliveryDate\": \"2025-10-01\", \"comment\": \"Faster\", \"color\": [\"GREY\"]}",
                        201
                },
                {
                        "{\"firstName\": \"Ivan\", \"lastName\": \"Ivanov\", \"address\": \"Moscow\", \"metroStation\": 4, \"phone\": \"+7 111 111 11 11\", \"rentTime\": 5, \"deliveryDate\": \"2025-10-01\", \"comment\": \"Faster\", \"color\": [\"GREY\", \"BLACK\"]}",
                        201
                },
                {
                        "{\"firstName\": \"Ivan\", \"lastName\": \"Ivanov\", \"address\": \"Moscow\", \"metroStation\": 4, \"phone\": \"+7 111 111 11 11\", \"rentTime\": 5, \"deliveryDate\": \"2025-10-01\", \"comment\": \"Faster\"}",
                        201
                }
        };
    }

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    @ParameterizedTest
    @MethodSource("provideJsonData")
    @DisplayName("Сheck correct order creation")
    public void checkCorrectOrderCreate(String json, int expectedResult){
        BasicActions login = new BasicActions();
        Response response = login.createOrder(json);
        orderCreationAssert(response, expectedResult);
    }

    @Step("Assert POST /api/v1/orders response")
    public void orderCreationAssert(Response response, int expectedResult){
        response.then().assertThat().body("track", notNullValue())
                .and()
                .statusCode(expectedResult);
    }
}

