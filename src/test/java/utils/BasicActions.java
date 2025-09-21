package utils;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BasicActions {

    @Step("User login")
    public Response userLogin(String json){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(json)
                .post("/api/v1/courier/login");
    }

    @Step("Create user")
    public Response createUser(String json){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(json)
                .post("/api/v1/courier");
    }

    @Step("Remove user")
    public void deleteUser(String id){
         given()
                .header("Content-type", "application/json")
                .delete("/api/v1/courier/" + id);
    }

    @Step("Create order")
    public Response createOrder(String json){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(json)
                .post("/api/v1/orders");
    }

    @Step("Get order list")
    public Response getOrders(){
        return given()
                .header("Content-type", "application/json")
                .get("/api/v1/orders");
    }

}
