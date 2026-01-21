package pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.Autoconstant;
import basepage.BasePage;
import testdata.ExcelLibrary;


public class CreateTypeOfWork extends BasePage implements Autoconstant {

	public WebDriver driver;
	public String typesOfWorkName;
	
	@FindBy(xpath="//input[@placeholder='Enter name']")
	private WebElement newWorkNameTextBox;
	
	@FindBy(xpath="//span[text()='Save']/..")
	private WebElement saveButton;
	
	@FindBy(xpath="//span[text()='Assignment']/../../..")
	private WebElement editWorkClick;
	
	@FindBy(xpath="//input[@placeholder='Enter name']")
	private WebElement editNameTextBox;
	
	@FindBy(xpath="//span[text()='Save']/..")
	private WebElement editSaveButton;
	public CreateTypeOfWork(WebDriver driver) throws IOException 
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	public void addNewWorkMethod() throws IOException
	{
		waitElementVisibility(driver, newWorkNameTextBox);
		
		typesOfWorkName = ExcelLibrary.getStringValueFromCell("worktype", 0, 0);
		newWorkNameTextBox.sendKeys(typesOfWorkName);
		
		javascriptClick(driver, saveButton);
		
	}
	
	public void editWork(String editedWorkname)
	{
		waitElementClickable(driver, editWorkClick);
		javascriptClick(driver, editWorkClick);
		
		waitElementClickable(driver, editNameTextBox);
		javascriptClick(driver, editNameTextBox);
		
		clearDeletewithoutAssert(editNameTextBox, driver);
		
		waitElementClickable(driver, editNameTextBox);
		editNameTextBox.sendKeys(editedWorkname);
		
		waitElementClickable(driver, editSaveButton);
		editSaveButton.click();
		
	}
	
	
	
}
