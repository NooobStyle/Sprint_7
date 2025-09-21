import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.hamcrest.Matcher;
import org.junit.jupiter.api.*;
import utils.BasicActions;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class LoginTests {

    static String id;

    @BeforeEach
    @Step("Prepare data for test")
    public void setUpAll() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
        String createJson = "{\"login\": \"test499\", \"password\": \"321321\", \"firstName\": \"Test\"}";
        String loginJson = "{\"login\": \"test499\", \"password\": \"321321\"}";
        BasicActions login = new BasicActions();
        login.createUser(createJson);
        id = login.userLogin(loginJson).jsonPath().get("id").toString();
    }

    @Test
    @DisplayName("Check success login")
    public void checkSuccessLogin() {
        String json = "{\"login\": \"test499\", \"password\": \"321321\"}";
        BasicActions login = new BasicActions();
        Response response = login.userLogin(json);
        assertResponse(response, 200, "id", notNullValue());
    }

    @Test
    @DisplayName("Check login with incorrect password")
    public void checkLoginWithWrongPassword() {
        String json = "{\"login\": \"test499\", \"password\": \"32132\"}";
        BasicActions login = new BasicActions();
        Response response = login.userLogin(json);
        assertResponse(response, 404, "message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Check login without Login/password")
    public void checkLoginWithoutLoginOrPassword() {
        String json = "{\"login\": \"\", \"password\": \"321321\"}";
        BasicActions login = new BasicActions();
        Response response = login.userLogin(json);
        assertResponse(response, 400, "message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Check non-existent login")
    public void checkWrongUserLogin() {
        String json = "{\"login\": \"test9191\", \"password\": \"321321\"}";
        BasicActions login = new BasicActions();
        Response response = login.userLogin(json);
        assertResponse(response, 404, "message", equalTo("Учетная запись не найдена"));
    }

    @AfterEach
    @Step("Clean test data after test")
    public void deleteUser() {
        BasicActions login = new BasicActions();
        login.deleteUser(id);
    }

    @Step("Assert POST /api/v1/courier/login response")
    private void assertResponse(Response response, int expectedStatus, String jsonKey, Matcher<?> matcher) {
        response.then()
                .assertThat()
                .body(jsonKey, matcher)
                .and()
                .statusCode(expectedStatus);
    }
}
