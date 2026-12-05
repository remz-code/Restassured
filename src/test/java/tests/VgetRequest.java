package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class VgetRequest 
{
	
	@Test
	public void validategetRequest()
	{
		
		given()
		.header("Content-Type","application/json")
		
		.when()
		 .post("https://jsonplaceholder.typicode.com/posts/1")
		 
		 .then()
		  .log().all()
		  .statusCode(201)
		  .body("id",equalTo(1))
		  .body("userId",equalTo(1))
		  .body("title",notNullValue())
		  .time(lessThan(5000L));
		  
		
	}

}
