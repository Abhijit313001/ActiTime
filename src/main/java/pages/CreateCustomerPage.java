package pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.Autoconstant;
import basepage.BasePage;
import testdata.ExcelLibrary;

public class CreateCustomerPage extends BasePage implements Autoconstant {
	public WebDriver driver;
	public String customerName; 
	
	@FindBy(xpath="(//input[@placeholder=\"Enter Customer Name\"])[2]")
	private WebElement customerNameTextbox;
	
	@FindBy(xpath="//div[text()=\"Create Customer\"]")
	private WebElement createCustomerButton;
	
	public CreateCustomerPage(WebDriver driver) throws IOException
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void customerDetails() throws IOException
	{
		waitElementVisibility(driver,customerNameTextbox);		
		//customerNameTextbox.sendKeys(customerName);
		
		customerName= ExcelLibrary.getStringValueFromCell("customer", 0, 0);
		customerNameTextbox.sendKeys(customerName);
		createCustomerButton.click();
	}
	
}
