package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import autoconstant.Autoconstant;
import basepage.BasePage;


public class HomePage extends BasePage implements Autoconstant{

	public WebDriver driver;
	
	@FindBy(xpath="//span[text()='Tasks']")
	private WebElement taskLink;
	
	@FindBy(xpath="//div[@class=\"pages-navigation-Popups-ProfilePopup-userProfileButton--A8YEuKGx\"]")
	private WebElement logOutButton;
	
	@FindBy(xpath="//div[text()='Logout']")
	private WebElement logoutLink;
	
	@FindBy(xpath="//span[text()='List Management']")
	private WebElement listManagementButton;
	
	@FindBy(xpath="//span[text()='Users']")
	private WebElement usersLink;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void homePageNavigation() throws InterruptedException
	{
		waitUrlContains(driver,"/timetrack/enter.do");
		Assert.assertEquals(driver.getCurrentUrl(), "https://online.actitime.com/it22/timetrack/enter.do",
				"Not Navigated to Home Page");
		Reporter.log("Navigated to Home Page",true);
		
		
	}
	
	public void taskMethod()
	{
		waitElementVisibility(driver, taskLink);
		taskLink.click();
	}
	
	public void listManagementLinkMethod()
	{
		waitElementVisibility(driver, listManagementButton);
		javascriptClick(driver, listManagementButton);
	}
	
	public void usersLinkMethod()
	{
		waitElementVisibility(driver, usersLink);
		/*
		 * try { usersLink.click(); } catch (Exception e) {
		 * js.executeScript("arguments[0].click()", usersLink); }
		 */
		 javascriptClick(driver, usersLink);
	}

	public void logoutMethod()
	{
		waitElementVisibility(driver, logOutButton);
		javascriptClick(driver, logOutButton);
		
		waitElementVisibility(driver, logoutLink);
		javascriptClick(driver, logoutLink);
	}
	
	
}
