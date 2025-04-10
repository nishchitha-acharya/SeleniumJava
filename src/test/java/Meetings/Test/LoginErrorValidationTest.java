package Meetings.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import Meetings.PageObjects.LoginPage;
import Meetings.TestComponent.TestBase;

public class LoginErrorValidationTest extends TestBase {
	

	@Test(dataProvider = "getData" ,groups = {"ErrorValidation"})
	//@Test
	//public void Login(String EmailId, String password) throws IOException
	public void Login(HashMap<String , String > input) throws IOException 
	{
		//WebDriver driver =initialization();
		launchApplication();
		//driver.get("https://performanceautomation.engagedly.com/sign_in?logout=success");
		LoginPage loginpage = new LoginPage(driver);
		//loginpage.login("adminperformance@teamyogi.com", "Welcome@1234");
		//loginpage.login(EmailId, password);
		loginpage.login(input.get("email"), input.get("password"));
		String error = driver.findElement(By.xpath("//div[@class='toast-message']")).getText();
		System.out.println(error);
		Assert.assertEquals("Email and Password did not match.", error);	
	}
	

	

	
   @DataProvider
   public Object[][] getData() throws  IOException
	
	{
		
		List<HashMap<String , String >> data =getJsonData(System.getProperty("user.dir")+"\\src\\test\\java\\Meetings\\Data\\LoginData.json");
		 Object[][] testData = new Object[data.size()][1]; // Each test case is in a separate row
	        for (int i = 0; i < data.size(); i++) {
	            testData[i][0] = data.get(i); // Storing each HashMap in Object array
	        }
	        return testData;
	}


//	@DataProvider
//	public Object[][] getData()
	
//	{
//		return new Object[][]  {
//				{"adminperformance@teamyogi.com", "Welcome@1234"},
//				{"adminperformance@teamyogi.com", "Welcome@1235"}
//				};
//	}
   /*HashMap<String, String> map = new HashMap();
	map.put("email", "adminperformance@teamyogi.com");
	map.put("password", "Welcome@1234");
	HashMap<String, String> map1 = new HashMap();
	map1.put("email", "adminperformance@teamyogi.com");
	map1.put("password", "Welcome@1235"); */
	
	
}