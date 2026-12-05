package tests;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;
public class GetApiExtract 
{
	@Test
	public void extractBody()
	{
		Response response=
				given()
				.when()
				  .get("https://jsonplaceholder.typicode.com/users/1");
		
		    int id=response.path("id");
		   String name=response.path("name");
		   String email=response.path("email");
		    
		
		   System.out.println(id);
		   System.out.println(name);
		   System.out.println(email);
				  
	}

}
