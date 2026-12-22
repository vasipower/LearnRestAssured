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

public class NestedResonseJson {
	
	
private	String userNamedData;
	
	@Test 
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
		
		
		userNamedData=response.jsonPath().getString("json.username");
		System.out.println("Response Password->>>  "+userNamedData);
		
		//Assert.assertEquals(actualUserID, 1, "User ID not matching ->>> ");
		
	}

	

	@Test 	(dependsOnMethods = "TestUpdateAPI")
	public void PassingHeadertokeen() {

		
		Response response=given().header("Content-type","application/json; charset=UTF-8")
				.header("Authorization", "Bearer " +userNamedData)
				.when()
				.request(Method.GET, "https://postman-echo.com/headers");
		
		
		System.out.println(response.getStatusCode());
		
	
		
		System.out.println(
				"As String ->>> "+response.asString());
		System.out.println(
				"As Pretty String ->>> "+response.asPrettyString());
		
		
		//Assert.assertEquals(actualUserID, 1, "User ID not matching ->>> ");
		
	}
	
	

}
