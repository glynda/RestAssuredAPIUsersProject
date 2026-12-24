package restassuredapi;

import Constants.ApiKey;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;


public class GetAllUsers extends BaseTest {
    @Test
    public void getAllUsersTest1(){
        Map<String, String> Headers = new HashMap<>();
        Headers.put("x-api-key", ApiKey.appid);

        RestAssured.given()
                .baseUri("https://reqres.in")
                .headers(Headers)
                .when()
                .get("/api/users?page=2")
                .then()
                .log()
                .all()
                .statusCode(200);
    }

    @Test
    public void getAllUsersTest2(){
        Map<String, String> Headers = new HashMap<>();
        Headers.put("x-api-key", ApiKey.appid);

        RestAssured.baseURI = "https://reqres.in";
        RequestSpecification request = RestAssured.given().headers(Headers);
        Response response =  request.get("/api/users?page=2");
        String strResponse = response.body().asString();
        System.out.println(strResponse);
        System.out.println("Status code: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), 200);
    }

}
