package restassuredapi;

import Constants.ApiKey;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;


public class GetSingleUser extends BaseTest {

    @Test
    public void getSingleUserTest1(){
        Map<String, String> Headers = new HashMap<>();
        Headers.put("x-api-key", ApiKey.appid);

        RestAssured.given()
                .baseUri("https://reqres.in/api/users")
                .headers(Headers)
                .when()
                .get("/9")
                .then()
                .log()
                .all()
                .statusCode(200)
                .body("data.first_name", Matchers.equalTo("Tobias"));
    }
    @Test
    public void getSingleUserTest2(){
        Map<String, String> Headers = new HashMap<>();
        Headers.put("x-api-key", ApiKey.appid);

        RestAssured.baseURI = "https://reqres.in/api/users";
        RequestSpecification request = RestAssured.given().headers(Headers);
        Response response =  request.get("/9");
        String strResponse = response.body().asString();
        System.out.println(strResponse);
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().get("data.first_name"), "Tobias");
    }
}
