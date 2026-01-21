package pages;


import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import autoconstant.Autoconstant;
import basepage.BasePage;


public class TaskPage extends BasePage implements Autoconstant{

	WebDriver driver;
	
	@FindBy(xpath="//div[@class='addNewButton']")
	private WebElement addButton;
	
	@FindBy(xpath="//div[@class='item createNewCustomer']")
	private WebElement addCustomerLink;
	
	@FindBy(xpath="//div[@class='itemsContainer']//div[contains(@class,'customer')]")
	private List<WebElement> customersList;
	
	
	public TaskPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void addButtonMethod()
	{
		waitElementVisibility(driver, addButton);
		javascriptClick(driver, addButton);
	}
	
	public void addCustomerMethod()
	{
		waitElementVisibility(driver, addCustomerLink);
		javascriptClick(driver, addCustomerLink);
	}
	
	public void customerNameAddedValidation(String name)
	{
		Assert.assertTrue(customersList.stream().anyMatch(e->e.getText().contains(name)), 
				"Customer not added: " +name);
		Reporter.log("Customer Added: "+name, true);
	}
	
	public void customerNameEditValidation(String name)
	{
		Assert.assertTrue(customersList.stream().anyMatch(e->e.getText().contains(name)), 
				"Customer not Edited: " +name);
		Reporter.log("Customer Edited: "+name, true);
	}
	
	public void customerNameDeletedValidation(String name)
	{
		  Assert.assertTrue(customersList.stream().noneMatch(c->c.getText().contains( name)), 
				  "Customer Not Deleted:- " + name); 
		  Reporter.log("Customer Deleted: " + name, true);
	}
	
	
}
