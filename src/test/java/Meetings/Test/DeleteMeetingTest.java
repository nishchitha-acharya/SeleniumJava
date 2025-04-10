package Meetings.Test;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.Test;

import Meetings.PageObjects.LoginPage;
import Meetings.TestComponent.TestBase;

public class DeleteMeetingTest extends TestBase {

	
		
		WebDriver driver;
		@Test
		public void DeleteMeeting()
		{
			
			launchApplication();
			LoginPage login = new LoginPage(driver);
			
		
		}

}
