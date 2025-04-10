package Meetings.Test;



import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Meetings.PageObjects.CreateMeetingPage;
import Meetings.PageObjects.LoginPage;
import Meetings.PageObjects.NavigationToMeetingPage;
import Meetings.TestComponent.TestBase;

public class CreateMeetingTest extends TestBase{
    @Test
	public void createMeeting() throws IOException {
		// TODO Auto-generated method stub
	
	//WebDriver driver = initialization();
		//launchApplication();
		
		//driver.get("https://performanceautomation.engagedly.com/");
		//launchApplication();
		//String url = prop.getProperty("url");
       // driver.get(url);
    	//Thread.sleep(2000);
		LoginPage loginpage = new LoginPage(driver);
		NavigationToMeetingPage nav=loginpage.login("adminperformance@teamyogi.com", "Welcome@123");
		//Thread.sleep(3000);
		nav.NavigateToWorkspace();
		CreateMeetingPage createmeeting=nav.clickMeetings();	
		createmeeting.closeIntegratedPopup();
		createmeeting.clickOnAddButton();	
		createmeeting.clickOnNewMeetingOption();	
		createmeeting.enterMeetingTitle("Meeting demo");
		createmeeting.searchAndAddParticipant();
		
		
		
		
		
	}
	

}
