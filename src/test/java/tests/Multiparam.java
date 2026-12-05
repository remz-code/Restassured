package tests;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Multiparam 
{
	@Test
	public void multipleParam()
	{
		
		Response response=
				given()
				   .queryParam("userId",1)
				   .queryParam("title","sunt aut facere repellat "
				   		+ "provident occaecati excepturi optio reprehenderit")
				   
				   .when()
				     .get("https://jsonplaceholder.typicode.com/posts/1");
		
		response.prettyPrint();
		
	}

}
