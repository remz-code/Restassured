package tests;
import static io.restassured.RestAssured.*;

public class Pathparam 
{
	
	public void pathParamEx()
	{
		
		given()
		 .pathParam("id",1)
		 
		 .when()
		   .get("https://jsonplaceholder.typicode.com/posts/{id}")
		
		.then()
		   .statusCode(200);
 	}

}
