package tests;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;




public class QueryparamEx1 {

	@Test
	public void QParam() 
	{
		
		 given()
         .header("Accept", "application/json")
         .queryParam("userId", 1)

     .when()
         .get("https://jsonplaceholder.typicode.com/posts")

     .then()
         .statusCode(200)
         .log().all()
         .body("$", not(empty()));

				    
				  
				  

	}

}
