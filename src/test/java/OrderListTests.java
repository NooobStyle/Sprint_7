import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import utils.BasicActions;

public class OrderListTests {

    @Test
    @DisplayName("Сheck getting order list")
    public void checkGetOrders(){
        BasicActions login = new BasicActions();
        Response response = login.getOrders();
        OrderListSteps.getOrdersAssert(response);
    }

}
