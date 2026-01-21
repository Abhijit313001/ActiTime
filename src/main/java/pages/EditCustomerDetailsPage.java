package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.Autoconstant;
import basepage.BasePage;


public class EditCustomerDetailsPage extends BasePage implements Autoconstant
{

	WebDriver driver;
	
	@FindBy(xpath="//div[@class=\"itemsContainer\"]//div[text()='abhijit']/../..//div[@class='editButton']")
	private WebElement editCustomerDetailsButton;
	
	@FindBy(xpath="(//div[@class='nameLabel'])[1]")
	private WebElement customerNameLabel;
	
	@FindBy(xpath="//input[@placeholder=\"Enter Customer Name\"]")
	private WebElement inputCustomerNameTextBox;
	
	public EditCustomerDetailsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void editCustomerDetailsMethod(String name)
	{
		waitElementVisibility(driver, editCustomerDetailsButton);
		javascriptClick(driver, editCustomerDetailsButton);

		waitElementClickable(driver, customerNameLabel);
		javascriptClick(driver, customerNameLabel);
		
		waitElementClickable(driver, inputCustomerNameTextBox);
		javascriptClick(driver, inputCustomerNameTextBox);
		
		clearDeletewithoutAssert(inputCustomerNameTextBox, driver);
		
		waitElementClickable(driver, inputCustomerNameTextBox);
		inputCustomerNameTextBox.sendKeys(name);
		
		waitElementVisibility(driver, inputCustomerNameTextBox);
		inputCustomerNameTextBox.sendKeys(Keys.ENTER);
	}
	
}
