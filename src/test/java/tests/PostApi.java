package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class PostApi 
{
	
	@Test
	public void postRequest()
	{
		
		 given()
         .header("Content-Type", "application/json")
         

     .when()
         .post("https://jsonplaceholder.typicode.com/posts")

     .then()
         .statusCode(201)
         .body("id", equalTo(101));
		
	}

}
