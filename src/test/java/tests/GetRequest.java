package tests;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;



public class GetRequest 
{
	@Test
	public void extractEmployeeDetails()
	 {
	
		String name=
				given()
				.when()
				    .get("https://jsonplaceholder.typicode.com/users/1")
				.then()
				   .statusCode(200)
				   .extract()
				   .path("name");
		
		System.out.println("Employee name"+ name);
	

}
}
