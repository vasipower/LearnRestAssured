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

public class PutMethodUsingInputFile {
	
	@Test (priority=1)	
	public void TestUpdateAPI() {
		
		
	
		File inputjson=new File("src/test/resources/payload.json");

		
		Response response=given().header("Content-type","application/json; charset=UTF-8")
				.body(inputjson)
				.when()
				.request(Method.PUT, "https://jsonplaceholder.typicode.com/posts/1");
		
		
		System.out.println(response.getStatusCode());
		
		System.out.println(response.asString());
		
		
		int actualUserID=response.jsonPath().getInt("userId");
		
		Assert.assertEquals(actualUserID, 1, "User ID not matching ->>> ");
		
	}
	
	
	
	
	//@Test (priority=2)
	
	@Test (dependsOnMethods = {"TestUpdateAPI"})
	
	public void adaafa() {
		
		
		System.out.println("wow");
	}
	
	
	

	
	//@Test (priority=3)
	
	@Test (dependsOnMethods = {"adaafa"})
	
	public void sffaaa() {
		
		
		System.out.println("close()");
	}
	
	
	
	
	//@Test (priority=4)
	@Test (dependsOnMethods = {"sffaaa"})
	
	public void egeeee() {
		
		
		System.out.println("open()");
	}
	
	
	
	

}
