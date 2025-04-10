package Meetings.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import junit.framework.Assert;



public class Test1 {
	WebDriver driver = new ChromeDriver();
	@BeforeTest
	public void launchUrl() {
		driver.get("https://practice.expandtesting.com/login");
		driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
	}
	@Test(dataProvider = "getData")
	// @Test
	// public void Login(String EmailId, String password) throws IOException
	public void LoginIn(HashMap<String, String> input) throws IOException {
		driver.findElement(By.id("username")).sendKeys(input.get("username"));
		driver.findElement(By.id("password")).sendKeys(input.get("password"));
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		String text = driver.findElement(By.xpath("//div/b")).getText();
		Assert.assertEquals(text, "Your username and password is invalid!");
	}
	@DataProvider
	public Object[][] getData() throws IOException
	{
		ObjectMapper mapper = new ObjectMapper();
		String jsonContent = Files.readString(Paths.get(
				System.getProperty("user.dir")+"\\src\\test\\java\\Meetings\\Data\\loginDataSample.json"),
				StandardCharsets.UTF_8);
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		Object[][] testData = new Object[data.size()][1]; // Each test case is in a separate row
		for (int i = 0; i < data.size(); i++) {
			testData[i][0] = data.get(i); // Storing each HashMap in Object array
		}
		return testData;
	}

}
