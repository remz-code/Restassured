package tests;


import static io.restassured.RestAssured.*;


import io.restassured.response.Response;

public class GetAPI 
{
	 public static void main(String[] args)
	 {
		  Response response =given()
		                .baseUri("https://jsonplaceholder.typicode.com")
		            .when()
		                .get("/users/1");

		        response.prettyPrint();

		        System.out.println("Status Code: " + response.statusCode());

}
}
