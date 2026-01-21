package pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.Autoconstant;
import basepage.BasePage;
import testdata.ExcelLibrary;


public class CreateLeaveTypePage extends BasePage implements Autoconstant {

	public WebDriver driver;
	public String leaveTypeName;
	
	
	@FindBy(xpath="//input[@placeholder='Enter name']")
	private WebElement leaveTypeNameTextBox;
	
	@FindBy(xpath="//span[text()='Save']/..")
	private WebElement saveButton;
	
	@FindBy(xpath="//span[text()='Personal']/../../..")
	private WebElement editLeaveClick;
	
	@FindBy(xpath="//input[@placeholder='Enter name']")
	private WebElement editEnterNameTextBox;
	
	@FindBy(xpath="//span[text()='Save']/..")
	private WebElement editSaveButton;
	
	public CreateLeaveTypePage(WebDriver driver) throws IOException
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void newLeaveTypeMethod() throws IOException 
	{
		waitElementVisibility(driver, leaveTypeNameTextBox);
		
		leaveTypeName = ExcelLibrary.getStringValueFromCell("leavetype", 0, 0);
		leaveTypeNameTextBox.sendKeys(leaveTypeName);
		
		javascriptClick(driver, saveButton);
	}
	
	public void editLeave(String leaveName)
	{
		waitElementClickable(driver, editLeaveClick);
		editLeaveClick.click();

		waitElementClickable(driver, editEnterNameTextBox);
		
		clearDeletewithoutAssert(editEnterNameTextBox, driver);
		waitElementClickable(driver, editEnterNameTextBox);
		editEnterNameTextBox.sendKeys(leaveName);
		
		waitElementClickable(driver, editSaveButton);
		javascriptClick(driver, editSaveButton);
	}
	
	
}
