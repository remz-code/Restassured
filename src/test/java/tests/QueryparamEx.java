package tests;
import static io.restassured.RestAssured.*;

public class QueryparamEx 
{
	
	public void queryParamEx()
	{
		
		   given()
		    .queryParam("userId",1)
		    
		    .when()
		       .get("https://jsonplaceholder.typicode.com/posts")
		       
		     .then()
		        .statusCode(200);
	}

}
