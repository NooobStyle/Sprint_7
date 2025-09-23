import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import utils.BasicActions;
import utils.CreateUserData;
import utils.LoginData;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class LoginTests {

    static String id;

    @BeforeEach
    @Step("Prepare data for test")
    public void setUpAll() {
        CreateUserData createUserData = new CreateUserData("test499", "321321" , "Test");
        LoginData loginData = new LoginData("test499", "321321");
        BasicActions login = new BasicActions();
        login.createUser(createUserData);
        id = login.userLogin(loginData).jsonPath().get("id").toString();
    }

    @Test
    @DisplayName("Check success login")
    public void checkSuccessLogin() {
        LoginData loginData = new LoginData("test499", "321321");
        BasicActions login = new BasicActions();
        Response response = login.userLogin(loginData);
        LoginSteps.assertResponse(response, 200, "id", notNullValue());
    }

    @Test
    @DisplayName("Check login with incorrect password")
    public void checkLoginWithWrongPassword() {
        LoginData loginData = new LoginData("test499", "32132");
        BasicActions login = new BasicActions();
        Response response = login.userLogin(loginData);
        LoginSteps.assertResponse(response, 404, "message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Check login without Login/password")
    public void checkLoginWithoutLoginOrPassword() {
        //String json = "{\"login\": \"\", \"password\": \"321321\"}";
        LoginData loginData = new LoginData(null, "321321");
        BasicActions login = new BasicActions();
        Response response = login.userLogin(loginData);
        LoginSteps.assertResponse(response, 400, "message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Check non-existent login")
    public void checkWrongUserLogin() {
        LoginData loginData = new LoginData("test9191", "321321");
        BasicActions login = new BasicActions();
        Response response = login.userLogin(loginData);
        LoginSteps.assertResponse(response, 404, "message", equalTo("Учетная запись не найдена"));
    }

    @AfterEach
    @Step("Clean test data after test")
    public void deleteUser() {
        BasicActions login = new BasicActions();
        login.deleteUser(id);
    }

}
