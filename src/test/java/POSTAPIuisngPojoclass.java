import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import io.restassured.http.Method;


public class POSTAPIuisngPojoclass {
	
	
	@Test
	void PostAPIValidation() {
		
		Pojoclass inputboday=new Pojoclass("vasista", "TV", "Testcase", 1) ;
		
		Response res1=given()
				.header("Content-type","application/json;" + "charset=UTF-8")
		
				.body(inputboday)
				.when()
.request(Method.POST,"https://jsonplaceholder.typicode.com/posts");
		
		Pojoclass responsepost=res1.as(Pojoclass.class);
		System.out.println("Response999 ->"+responsepost.getTitle());
		
		System.out.println("Response ->"+res1.asString());
		System.out.println("Response code -> "+res1.getStatusCode());
		
		
		System.out.println("Response Of Post Method -> " + res1.asString());

		Assert.assertEquals(res1.statusCode(), 201, "Status code is Wrong->");
		
		String titleFromResponsefromPostAPI = res1.jsonPath().getString("title");
		
		Assert.assertEquals(titleFromResponsefromPostAPI,"vasista","title mismatcg -->>>>>");
		
		
		
		String bodayFromResponsefromPostAPI = res1.jsonPath().getString("body");
		
		Assert.assertEquals(bodayFromResponsefromPostAPI,"TV","title mismatcg -->>>>>");
		
		
		
		
	}

}
