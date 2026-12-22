package Framework;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.io.File;
import java.net.Authenticator;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.Method;
import io.restassured.response.Response;

public class jsonplaceholderTests extends BaseTest {

	@Test
	void getMethodAPI() {

		Response res = given().header("Content-Type", "application/json").when().request(Method.GET, "/posts/1");

		res.then().statusCode(200);

		System.out.println("Response Of Get Method -> " + res.asString());

		Assert.assertEquals(res.statusCode(), 200, "Status code is Wrong->");

		int idfromResponse = res.jsonPath().getInt("id");

		Assert.assertEquals(idfromResponse, 1, "ID in the respnse does not match with expected value -> ");

		String titleFromResponse = res.jsonPath().getString("title");

		Assert.assertEquals(titleFromResponse,
				"sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
				"ID in the respnse does not match with expected value -> ");
		
		setlastreResponse(res);

	}

	@Test(dependsOnMethods = "getMethodAPI")
	void PostAPIValidation() {

		String inputboday = "{\n" + "  \"title\": \"vasista\",\n" + "  \"body\": \"class\",\n" + "  \"userId\": 99,\n"
				+ "  \"id\": 107\n" + "}\n" + "";

		Response res1 = given().header("Content-type", "application/json;" + "charset=UTF-8")

				.body(inputboday).when().request(Method.POST, "/posts");

		System.out.println("Response ->" + res1.asString());
		System.out.println("Response code -> " + res1.getStatusCode());

		System.out.println("Response Of Post Method -> " + res1.asString());

		Assert.assertEquals(res1.statusCode(), 201, "Status code is Wrong->");

		String titleFromResponsefromPostAPI = res1.jsonPath().getString("title");

		Assert.assertEquals(titleFromResponsefromPostAPI, "vasista", "title mismatcg -->>>>>");

		String bodayFromResponsefromPostAPI = res1.jsonPath().getString("body");

		Assert.assertEquals(bodayFromResponsefromPostAPI, "class", "title mismatcg -->>>>>");
		setlastreResponse(res1);


	}
	
	//@Test(dependsOnMethods = "getMethodAPI")
	public void TestUpdateAPI() {
		
		
		
		File inputjson=new File("src/test/resources/payload.json");

		
		Response response=given().header("Content-type","application/json; charset=UTF-8")
				.body(inputjson)
				.when()
				.request(Method.PUT, "/posts/1");
		
		
		System.out.println(response.getStatusCode());
		
		System.out.println(response.asString());
		
		
		int actualUserID=response.jsonPath().getInt("userId");
		
		Assert.assertEquals(actualUserID, 1, "User ID not matching ->>> ");
		setlastreResponse(response);

		
	}
	
	

	@Test
	void testJenkinjs() {
		
		System.out.println("Jenkins for CICD");
		
	}
	

}
