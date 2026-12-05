package tests;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;

public class GETAPIRequest 
{
	@Test
	public void getRequest()
	{
		 given().baseUri("https://jsonplaceholder.typicode.com")
		 
		 .when() .get("/users/1")

		 
		 .then()
         .statusCode(200)
         .body("id", equalTo(1)).body("username",equalTo("Bret")).body("name",equalTo("Leanne Graham") );
	}

}
