package tests;
import static io.restassured.RestAssured.*;

import java.util.List;

import io.restassured.response.Response;

public class Extractempname 
{
	
	public void extractEmpname()
	{
		
		Response response=
				given()
				.when()
				   .get("");
				   
				   int id=response.path("id");
				   String name=response.path("name");
				   List<String> skills=response.jsonPath().getList("skills");
				   
				   System.out.println(id);
				   System.out.println(name);
				   System.out.println(skills);
				
				   
				   
	}

}
