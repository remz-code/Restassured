package tests;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;
 class ExtractPath 
{
	@Test
	public void extractPath()
	{
		
		String title=
				given()
				.when()
				     .get("https://jsonplaceholder.typicode.com/posts/1")
				  .then()
				     .extract()
				     .path("title");
		
		System.out.println(title);
				     
				     
	}

}
