import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import io.restassured.http.Method;

public class PutMethod {
	
	@Test
	
	public void TestUpdateAPI() {
		
		
		String inputjson="{\n"
				+ "    \"id\": 1,\n"
				+ "    \"title\": \"foo\",\n"
				+ "    \"body\": \"bar\",\n"
				+ "    \"userId\": 1\n"
				+ "  }";
		

		
		Response response=given().header("Content-type","application/json; charset=UTF-8")
				.body(inputjson)
				.when()
				.request(Method.PUT, "https://jsonplaceholder.typicode.com/posts/1");
		
		
		System.out.println(response.getStatusCode());
		
		System.out.println(response.asString());
		
		
		int actualUserID=response.jsonPath().getInt("userId");
		
		Assert.assertEquals(actualUserID, 1, "User ID not matching ->>> ");
		
	}
	

}
