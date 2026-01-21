package pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.Autoconstant;
import basepage.BasePage;
import testdata.ExcelLibrary;


public class LoginPage extends BasePage implements Autoconstant{

	public WebDriver driver;
	
	
	@FindBy(id="username")
	private WebElement usernameTextbox;
	
	@FindBy(name="pwd")
	private WebElement passwordTextbox;

	@FindBy(id="loginButton")
	private WebElement loginButton;
	
	public LoginPage(WebDriver driver) throws IOException
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void reDirectToApp()
	{
		waitTitleContains(driver, "Login");
		validateTitle(driver, "actiTIME - Login");
	}
	
	public void loginMethod() throws IOException
	{
		waitElementVisibility(driver, usernameTextbox);
		String actualValueEmail = ExcelLibrary.getStringValueFromCell("login",0,0);
		usernameTextbox.sendKeys(actualValueEmail);
		
		waitElementVisibility(driver, passwordTextbox);
		String actualValuePass = ExcelLibrary.getStringValueFromCell("login",1,0);
		passwordTextbox.sendKeys(actualValuePass);
		
		waitElementVisibility(driver, loginButton);
		loginButton.click();
	}
	
}
