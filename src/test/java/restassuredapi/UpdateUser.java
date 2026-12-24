package restassuredapi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;

public class UpdateUser extends BaseTest {
   String appid = "b73dca3bebbb9c692ccbfd3b944c333c";
    @Test
    public void updateUserTest1(){
        Map<String, Object> Header = new HashMap<>();
        Header.put("Content-Type", ContentType.JSON);
        Header.put("Accept", ContentType.JSON);
        Header.put("x-api-key","free_user_3Mz9fc15kUWqYC4CjtJXhmMt2ah");

        Map<String, Object> BODY = new HashMap<>();
        BODY.put("email","glynda@reqres.in");

        RestAssured.given()
                .baseUri("https://reqres.in/api/users")
                .headers(Header)
                .body(BODY)
                .when()
                .put("4")
                .then()
                .log()
                .all()
                .statusCode(200);
    }
    @Test
    public void updateUserTest2() {
        Map<String, Object> Header = new HashMap<>();
        Header.put("Content-Type", ContentType.JSON);
        Header.put("Accept", ContentType.JSON);
        Header.put("x-api-key", "free_user_3Mz9fc15kUWqYC4CjtJXhmMt2ah");

        Map<String, Object> BODY = new HashMap<>();
        BODY.put("email", "glynda@reqres.in");

        RestAssured.baseURI = "https://reqres.in/api/users";

        RequestSpecification request = RestAssured.given();
        Response response = request.headers(Header).body(BODY).put("5");
        String strResponse = response.body().asString();
        System.out.println(strResponse);        
        System.out.println("StatusCode: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), 200);
    }
}
