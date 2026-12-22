import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import io.restassured.http.Method;

public class PassingThesessionToOtherAPI {
	
	@Test (priority=1)	
	public void TestUpdateAPI() {
		
		
	
		File inputjson=new File("src/test/resources/nestedjson.json");

		
		Response response=given().header("Content-type","application/json; charset=UTF-8")
				.body(inputjson)
				.when()
				.request(Method.POST, "https://postman-echo.com/post");
		
		
		System.out.println(response.getStatusCode());
		
	
		
		System.out.println(
				"As String ->>> "+response.asString());
		System.out.println(
				"As Pretty String ->>> "+response.asPrettyString());
		
		
		String passwordData=response.jsonPath().getString("headers.content-length");
		System.out.println("Response Password->>>  "+passwordData);
		
		//Assert.assertEquals(actualUserID, 1, "User ID not matching ->>> ");
		
	}

	

	
	
	

}
