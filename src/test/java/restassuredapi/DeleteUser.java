package restassuredapi;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DeleteUser extends BaseTest {
    @Test
    public void deleteUserTest1(){
        RestAssured.given()
                .baseUri("https://reqres.in/api/users")
                .when()
                .delete("/8")
                .then()
                .log()
                .all()
                .statusCode(204);
    }
     @Test
    public void deleteUserTest2(){
        RestAssured.baseURI = "https://reqres.in/api/users";
        RequestSpecification request = RestAssured.given();
        Response response =  request.delete("/7");
        String strResponse = response.body().asString();
        System.out.println(strResponse);
        System.out.println("Status code: " + response.getStatusCode()); 
        Assert.assertEquals(response.statusCode(), 204);
    }
}
