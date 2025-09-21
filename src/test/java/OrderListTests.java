import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import utils.BasicActions;

import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.*;

public class OrderListTests {


    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    @Test
    @DisplayName("Сheck getting order list")
    public void checkGetOrders(){
        BasicActions login = new BasicActions();
        Response response = login.getOrders();
        getOrdersAssert(response);
    }

    @Step("Assert GET /api/v1/orders response")
    public void getOrdersAssert(Response response){
        response.then().assertThat()
                .statusCode(200)
                .body("orders", notNullValue())
                .body("orders", hasSize(greaterThan(0)))
                .and();
        response.then().assertThat()
                .body("orders[0]", hasKey("id"))
                .body("orders[0]", hasKey("courierId"))
                .body("orders[0]", hasKey("firstName"))
                .body("orders[0]", hasKey("lastName"))
                .body("orders[0]", hasKey("address"))
                .body("orders[0]", hasKey("metroStation"))
                .body("orders[0]", hasKey("phone"))
                .body("orders[0]", hasKey("rentTime"))
                .body("orders[0]", hasKey("deliveryDate"))
                .body("orders[0]", hasKey("track"))
                .body("orders[0]", hasKey("color"))
                .body("orders[0]", hasKey("comment"))
                .body("orders[0]", hasKey("createdAt"))
                .body("orders[0]", hasKey("updatedAt"))
                .body("orders[0]", hasKey("status"));
    }
}
