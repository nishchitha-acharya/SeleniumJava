package Meetings.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver ;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(name ="user[user_name]")
	WebElement email ;
	
	@FindBy(name ="user[password]")
	WebElement password ;

	@FindBy(className ="signin-btn")
	WebElement login;
	
	public NavigationToMeetingPage login(String email1 , String password1) {
		email.sendKeys(email1);
		password.sendKeys(password1);
		login.click();
		NavigationToMeetingPage nav = new NavigationToMeetingPage(driver);
		return nav;
		
	}
	
}
