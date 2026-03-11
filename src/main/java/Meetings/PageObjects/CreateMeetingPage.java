package Meetings.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Meetings.AbstractComponents.AbstractClass;

public class CreateMeetingPage extends AbstractClass{
	WebDriver driver ;
	public CreateMeetingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(xpath ="//indigo-icon[@class='fa-regular fa-xmark']")
	private WebElement closeIcon ;
	
	@FindBy(xpath ="//indigo-text[text()='Add']")
	WebElement addButton ;
	@FindBy(xpath ="//indigo-option[text()='New meeting']")
	WebElement newMeeting ;

	@FindBy(css ="#meeting-title > input-field > input")
	WebElement meetingTitle ;
	
	
	@FindBy(xpath ="//indigo-search-select[@name='attendees']")
	WebElement participantSearchClick ;
	
	@FindBy(css="#participants-search-select > indigo-dropdown-menu > dropdown-search > input")
	WebElement search;
	
	By meetingtitle =By.cssSelector("#meeting-title > input-field > input");
	By searchByParticipant = By.cssSelector("#participants-search-select > indigo-dropdown-menu > dropdown-search > input");
	
	public void closeIntegratedPopup() {
		closeIcon.click();
	}
	public void clickOnAddButton() {
		addButton.click();
	}
	public void clickOnNewMeetingOption() {
		newMeeting.click();
	}
	public void enterMeetingTitle(String MeetingTitle1) {
		
		//wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#meeting-title > input-field > input")));
		presenceOfElement(meetingtitle);
		meetingTitle.sendKeys(MeetingTitle1);
	}
	
	public void searchAndAddParticipant()
	{
		//driver.findElement(By.xpath("//indigo-search-select[@name='attendees']")).click();
		participantSearchClick.click();
		presenceOfElement(searchByParticipant);
		search.sendKeys("atul");
		//driver.findElement(By.cssSelector("#participants-search-select > indigo-dropdown-menu > dropdown-search > input")).sendKeys("atul");
		
	}
	////input[@class='indigo-form-input search-field indigo-search-icon']/ancestor::indigo-dropdown-menu[@class='indigo-dd-0bhuevhhe1mhm6gqu8lm d-block']
}

