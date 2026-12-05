package tests;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class HeadParam 
{
	@Test
	public void headParam()
	{
		
		given()
		  .header("Accept","application/json")
		  .pathParam("id",1)
		  .queryParam("userId",1)
		  
		.when()
		  .get("https://jsonplaceholder.typicode.com/posts/{id}")
		  
		 .then()
		   .log().all()
		   .statusCode(200)
		// Check that header contains a value
		   .header("Content-Type",containsString("application/json"))
		// Check that header is not null
            .header("Content-Type",notNullValue())
		    .header("Content-Type","application/json; charset=utf-8");// Exact match
	}

}
