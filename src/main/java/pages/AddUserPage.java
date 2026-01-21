package pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.Autoconstant;
import basepage.BasePage;
import testdata.ExcelLibrary;


public class AddUserPage extends BasePage implements Autoconstant {

	public WebDriver driver;

	
	@FindBy(xpath="(//input[@name='firstName'])[2]")
	private WebElement firstNameTextBox;
	
	@FindBy(xpath="(//input[@name='lastName'])[2]")
	private WebElement lastNameTextBox;
	
	@FindBy(xpath="(//input[@name='email'])[2]")
	private WebElement emailTextBox;
	
	@FindBy(xpath="//div[@class='components_button submitBtn']")
	private WebElement saveAndSendInvitationButton;
	
	@FindBy(xpath="//span[text()='Close']")
	private WebElement closeIcon;
	
	@FindBy(xpath="(//div[@class=\"inputFieldsContainer\"])[2]")
	private WebElement inputFieldContainer;
	
	public AddUserPage(WebDriver driver) throws IOException
	{
		this.driver=driver;
	
		PageFactory.initElements(driver,this);
	}
	
	public void addUserMethod() throws IOException 
	{
		waitElementVisibility(driver,inputFieldContainer );
		
		String firstname = ExcelLibrary.getStringValueFromCell("user", 0, 0);
		waitElementClickable(driver, firstNameTextBox);
		javascriptClick(driver, firstNameTextBox);
		firstNameTextBox.sendKeys(firstname);
		
		String lastname = ExcelLibrary.getStringValueFromCell("user", 0, 1);
		waitElementClickable(driver, lastNameTextBox);
		javascriptClick(driver, lastNameTextBox);
		lastNameTextBox.sendKeys(lastname);
		
		String email = ExcelLibrary.getStringValueFromCell("user", 0, 2);
		waitElementClickable(driver, emailTextBox);
		emailTextBox.click();
		emailTextBox.sendKeys(email);
		
		waitElementClickable(driver, saveAndSendInvitationButton);
		saveAndSendInvitationButton.click();
		
		waitElementClickable(driver, closeIcon);
		closeIcon.click();
	}
}
