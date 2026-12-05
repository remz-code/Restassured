
package tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class PostApirequest {

    @Test
    public void createPost() {

        String requestBody = "{"
                + "\"title\":\"REST Assured Training\","
                + "\"body\":\"Learning API Automation\","
                + "\"userId\":1"
                + "}";

        given()
       .header("Content-Type","application/json")
       .body(requestBody)
       
       .when()
       .post("https://jsonplaceholder.typicode.com/posts")
       
       .then()
       .log().all()
       .statusCode(201)
       .body("title",equalTo("REST Assured Training"))
       .body("userId",equalTo(1));
        
    }
}
