package tests;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class ExtractResponse 
{
	@Test
	public void extractResponse()
			{
		       
		       Response response=
		    		   
		    		   given()
		    		   .when()
		    		      .get("https://jsonplaceholder.typicode.com/users/1");
		       
		       int id=response.path("id");
		       String skill=response.path("skills[0]");
		       
		       System.out.println(skill);
		    		      
		    		      
			}

}
