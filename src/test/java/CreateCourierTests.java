import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import utils.BasicActions;

import static org.hamcrest.CoreMatchers.equalTo;

public class CreateCourierTests {

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    @Test
    @DisplayName("Сheck successful account creation")
    public void checkSuccessAccountCreate(){
        String json = "{\"login\": \"test499\", \"password\": \"321321\", \"firstName\": \"Test\"}";
        BasicActions login = new BasicActions();
        Response response = login.createUser(json);
        response.then().assertThat().body("ok", equalTo(true))
                .and()
                .statusCode(201);
    }

    @Test
    @DisplayName("impossible to create two identical couriers")
    public void checkForDuplicateAccount(){
        String json = "{\"login\": \"test499\", \"password\": \"321321\", \"firstName\": \"Test\"}";
        BasicActions login = new BasicActions();
        login.createUser(json);
        Response response = login.createUser(json);
        createUserAssert(response, "message", "Этот логин уже используется. Попробуйте другой.", 409);
    }

    @Test
    @DisplayName("Сheck unsuccessful account creation without full data")
    public void checkAccountCreateWithoutFullData(){
        String json = "{\"login\": \"test499\"}";
        BasicActions login = new BasicActions();
        Response response = login.createUser(json);
        createUserAssert(response, "message", "Недостаточно данных для создания учетной записи", 400);
    }

    @Step("Clean test data after test")
    @AfterEach
    public void deleteUser() {
        String json = "{\"login\": \"test499\", \"password\": \"321321\"}";
        BasicActions login = new BasicActions();
        Response response = login.userLogin(json);
        if (response.statusCode() == 200){
            login.deleteUser(response.jsonPath().get("id").toString());
        }
    }

    @Step("Assert POST /api/v1/courier response")
    public <T> void createUserAssert(Response response, String jsonKey, T jsonValue, int expectedStatus){
        response.then().assertThat()
                .body(jsonKey, equalTo(jsonValue))
                .and()
                .statusCode(expectedStatus);
    }
}
