package Meetings.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NavigationToMeetingPage {

	
	WebDriver driver ;
	public NavigationToMeetingPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(id="myWorkSpace")
	WebElement workspace;

	@FindBy(id="nav_one_one")
	WebElement navigationLinkMeeting;
	
	public void NavigateToWorkspace() {
		Actions action = new Actions(driver);
        action.moveToElement(workspace).build().perform();
	}
	public CreateMeetingPage clickMeetings()
	{
		navigationLinkMeeting.click();
		CreateMeetingPage createmeeting = new CreateMeetingPage(driver);
		return createmeeting;
	}
}
