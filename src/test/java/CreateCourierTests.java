import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import utils.BasicActions;
import utils.CreateUserData;
import utils.LoginData;

import static org.hamcrest.CoreMatchers.equalTo;

public class CreateCourierTests {

    @Test
    @DisplayName("Сheck successful account creation")
    public void checkSuccessAccountCreate(){
        CreateUserData createUserData = new CreateUserData("test499", "321321" , "Test");
        BasicActions login = new BasicActions();
        Response response = login.createUser(createUserData);
        response.then().assertThat().body("ok", equalTo(true))
                .and()
                .statusCode(201);
    }

    @Test
    @DisplayName("impossible to create two identical couriers")
    public void checkForDuplicateAccount(){
        CreateUserData createUserData = new CreateUserData("test499", "321321" , "Test");
        BasicActions login = new BasicActions();
        login.createUser(createUserData);
        Response response = login.createUser(createUserData);
        CreateCourierSteps.createUserAssert(response, "message", "Этот логин уже используется. Попробуйте другой.", 409);
    }

    @Test
    @DisplayName("Сheck unsuccessful account creation without full data")
    public void checkAccountCreateWithoutFullData(){
        CreateUserData createUserData = new CreateUserData("test499");
        BasicActions login = new BasicActions();
        Response response = login.createUser(createUserData);
        CreateCourierSteps.createUserAssert(response, "message", "Недостаточно данных для создания учетной записи", 400);
    }

    @Step("Clean test data after test")
    @AfterEach
    public void deleteUser() {
        LoginData loginData = new LoginData("test499", "321321");
        BasicActions login = new BasicActions();
        Response response = login.userLogin(loginData);
        if (response.statusCode() == 200){
            login.deleteUser(response.jsonPath().get("id").toString());
        }
    }

}
