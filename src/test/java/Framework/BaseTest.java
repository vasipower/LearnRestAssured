package Framework;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BaseTest {

	@BeforeClass
	public void setUp() {

		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

	}
	
	private Response lastreResponse;
	
	
public void setlastreResponse(Response response) {
	
	this.lastreResponse=response;

}


public Response getlastreResponse() {
	
return lastreResponse;

}
}
