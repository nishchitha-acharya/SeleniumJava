package Meetings.TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.junit.BeforeClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Meetings.Data.DataProvider;
import Meetings.PageObjects.LoginPage;

public class TestBase {
	
	public WebDriver driver;
	public static Properties prop;
    @SuppressWarnings("deprecation")
	@BeforeMethod
	public WebDriver initialization() throws IOException
	{
		prop = new Properties();
		FileInputStream fl = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Meetings\\resources\\resources.properties");
		
		prop.load(fl);
		String browserName =	System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		//String browserName = prop.getProperty("browser");
	
		if(browserName.equalsIgnoreCase("chrome"))
		{
			
			//ChromeOptions option  = new ChromeOptions();
			//webDriverManager.chromedriver().setup();
			 driver = new ChromeDriver();
			
			
		}
		//prop.getProperty("url");
		else if (browserName.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
			
		}
		else if (browserName.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
			
		}
		
		//driver.get("https://performanceautomation.engagedly.com/");
		//driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(50, TimeUnit.SECONDS);
		launchApplication();
		
		return driver;

	
	}
	public List<HashMap<String, String>> getJsonData(String filepath) throws IOException 
	{
	 //String str =FileUtils.readFileToString(new File("C:\\Users\\nischitha.dn\\eclipse-workspace\\SeleniumJava\\src\\test\\java\\Meetings\\Data\\LoginData.json"));
	 ObjectMapper mapper = new ObjectMapper();
	 String jsonContent = Files.readString(Paths.get(filepath), StandardCharsets.UTF_8);
	// List<HashMap<String , String>> data= mapper.readValue(jsonContent, new TypeReference<List<HashMap<String , String >>>(){
	//});
	// return data; 
	 return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});
    }
	
	
	public void launchApplication () 
	{
		
		String url = prop.getProperty("url");
        driver.get(url);     
	 
	}
	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		driver.close();
	}
	
	public String Screenshot(String testCaseName , WebDriver driver) throws IOException
	{
		TakesScreenshot ts = ((TakesScreenshot)driver);
				File source = ts.getScreenshotAs(OutputType.FILE);
				File file = new File (System.getProperty("user.dir") + "//reports//" + testCaseName + ".png" );
				FileUtils.copyFile(source, file);
				return System.getProperty("user.dir") + "//reports +//" + testCaseName + ".png" ;
	}
	
	
}
