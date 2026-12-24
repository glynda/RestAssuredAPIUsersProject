package restassuredapi;

import Constants.ApiKey;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;
public class CreateUser extends BaseTest {
    @Test
    public void createUserTest1(){
        Map<String, Object> Header = new HashMap<>();
        Header.put("Content-Type", ContentType.JSON);
        Header.put("Accept", ContentType.JSON);
        Header.put("x-api-key","free_user_3Mz9fc15kUWqYC4CjtJXhmMt2ah");
        Map<String, Object> BODY = new HashMap<>();
        BODY.put("name","Glynda");
        BODY.put("job","IT");

        RestAssured.given()
                .baseUri("https://reqres.in/api/users")
                .headers(Header)
                .body(BODY)
                .when()
                .post()
                .then()
                .log()
                .all()
                .statusCode(201);
    }
    @Test
    public void createUserTest2() {
        Map<String, Object> Header = new HashMap<>();
        Header.put("Content-Type", ContentType.JSON);
        Header.put("Accept", ContentType.JSON);
        Header.put("x-api-key", "free_user_3Mz9fc15kUWqYC4CjtJXhmMt2ah");

        Map<String, Object> BODY = new HashMap<>();
        BODY.put("name","Glynda Surot");
        BODY.put("job","QA");

        RestAssured.baseURI = "https://reqres.in/api/users";

        RequestSpecification request = RestAssured.given();
        Response response = request.headers(Header).body(BODY).post();
        String strResponse = response.body().asString();
        System.out.println(strResponse);       
        System.out.println("StatusCode: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), 201);
    }
}
