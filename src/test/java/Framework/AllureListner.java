package Framework;

import org.testng.ITestListener;
import org.testng.ITestResult;

import io.qameta.allure.Allure;
import io.restassured.response.Response;

public class AllureListner  implements ITestListener{
	
	
	public void onTestSuccess(ITestResult result) {
		
		Object curretClass=result.getInstance();
		if(curretClass instanceof Framework.BaseTest) {
			
			Response  response =((Framework.BaseTest) curretClass).getlastreResponse();
			
			if(response!=null) {
				
				Allure.addAttachment("API Response", "application/json",response.getBody().asString());
			}
			
		}
		
	}
	

	
	
}



//allure generate allure-results --clean -o allure-report

//allure open allure-report