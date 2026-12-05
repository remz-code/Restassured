package tests;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class ExtractNestJson 
{
	
	public void extractJson()
	{
		Response response=
				given()
				.when()
				   .get("https://jsonplaceholder.typicode.com/users/1");
		
		
		int id=response.path("id");
		String street=response.path("address.street");
		
		System.out.println(id);
		System.out.println(street);
	}

}
