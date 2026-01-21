package pages;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.Autoconstant;
import basepage.BasePage;



public class DeleteCustomer extends BasePage implements Autoconstant {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	@FindBy(xpath="(//div[text()='ACTIONS']/..)[1]")
	private WebElement actionsButton;
	
	@FindBy(xpath="(//div[text()='Delete'])[2]")
	private WebElement deleteButton;
	
	@FindBy(xpath="//span[text()='Delete permanently']/..")
	private WebElement deletePermanentlyButton;
	
	public DeleteCustomer(WebDriver driver) 
	{
		this.driver=driver;
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(30));
		this.js = (JavascriptExecutor) driver;
		
		PageFactory.initElements(driver,this);
	}
	
	public void deleteCustomerDetailsMethod()
	{
		waitElementClickable(driver, actionsButton);
		actionsButton.click();
	   
		waitElementClickable(driver, deleteButton);
		deleteButton.click();
		
		waitElementClickable(driver, deletePermanentlyButton);
		deletePermanentlyButton.click();
		
	}
}
