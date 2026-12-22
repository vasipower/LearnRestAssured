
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

public class DeleteAPI {

	@Test(priority = 1)
	public void TestDeleteRecord() {

		Response response = given().header("Content-type", "application/json; charset=UTF-8")

				.when().request(Method.DELETE, "https://jsonplaceholder.typicode.com/posts/1");

		response.then().log().all(); // prints the logs of everything

		// response.then().log().ifValidationFails().statusCode(200); // prints the logs
		// only if the condition fails

		System.out.println(response.getStatusCode());

		System.out.println("As String ->>> " + response.asString());

		String res = response.asString().trim();

		Assert.assertEquals(res, "{}", "Response boday not empty");

	}

}
