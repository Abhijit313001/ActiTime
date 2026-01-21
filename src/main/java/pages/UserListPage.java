package pages;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import autoconstant.Autoconstant;
import basepage.BasePage;
import testdata.ExcelLibrary;


public class UserListPage extends BasePage implements Autoconstant {

	public WebDriver driver;

	@FindBy(xpath = "//div[text()='New User']/..")
	private WebElement newUserButton;

	@FindBy(xpath = "//tr[contains(@class,'userListRow')]//span[@class=\"userNameSpan\"]")
	private List<WebElement> usersList;

	@FindBy(xpath = "//span[text()='kumar, Akhaya']/../../../..")
	private WebElement editUserDetailsClick;

	@FindBy(xpath = "(//input[@placeholder=\"First Name\"])[2]")
	private WebElement editFirstNameTextbox;

	@FindBy(xpath = "(//input[@placeholder='Last Name'])[2]")
	private WebElement editLastNameTextbox;

	@FindBy(xpath = "(//div[@class=\"hideButton_panelContainer\"])[1]")
	private WebElement closeIconUserEditButton;

	@FindBy(xpath = "//span[text()='Kumar, Akshaya']/../../../..")
	private WebElement deleteUserDetailsClick;

	@FindBy(xpath = "//div[text()='DELETE']/..")
	private WebElement deleteUserButton;

	public UserListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void newUserMethod() 
	{
		waitElementVisibility(driver, newUserButton);
		javascriptClick(driver, newUserButton);
	}

	public void validateUserAdded() throws IOException {
		
		String name = ExcelLibrary.getStringValueFromCell("user", 0, 0);
		Assert.assertTrue(usersList.stream().anyMatch(u -> u.getText().contains(name)), "User not Added"+ name);
		Reporter.log("User Added: " + name, true);
	}

	public void editUser() throws IOException {
		waitElementClickable(driver, editUserDetailsClick);
		javascriptClick(driver, editUserDetailsClick);

		waitElementClickable(driver, editFirstNameTextbox);
		javascriptClick(driver, editFirstNameTextbox);
		clearDeletewithoutAssert(editFirstNameTextbox, driver);
		
		String firstname = ExcelLibrary.getStringValueFromCell("user", 1, 0);
		editFirstNameTextbox.sendKeys(firstname);

		waitElementClickable(driver, editLastNameTextbox);
		javascriptClick(driver, editLastNameTextbox);
		clearDeletewithoutAssert(editLastNameTextbox, driver);
		
		
		String lastname = ExcelLibrary.getStringValueFromCell("user", 1, 1);
		editLastNameTextbox.sendKeys(lastname);

		editLastNameTextbox.sendKeys(Keys.ENTER);
		waitElementClickable(driver, closeIconUserEditButton);
		javascriptClick(driver, closeIconUserEditButton);
	}

	public void validateEditedUserDetails() throws IOException 
	{
		String firstname = ExcelLibrary.getStringValueFromCell("user", 1, 0);
		Assert.assertTrue(usersList.stream().anyMatch(u ->u.getText().contains(firstname)),
				"User not Edited");
		Reporter.log("User Edited " + firstname, true);
	}

	public void deleteUser() throws InterruptedException {
		Thread.sleep(1000);
		waitElementClickable(driver, deleteUserDetailsClick);
		javascriptClick(driver, deleteUserDetailsClick);
		waitElementClickable(driver, deleteUserButton);
		javascriptClick(driver, deleteUserButton);
		alertAccept(driver);
		/*
		 * Alert alert = driver.switchTo().alert(); alert.accept();
		 */
	}

	public void validateDeletedUserDetails() throws IOException {
		
		String firstname = ExcelLibrary.getStringValueFromCell("user", 1, 0);
		for(WebElement e : usersList) 
		{ //System.out.println(e.getText());
		  if(!(e.getText().contains(firstname)))
		  {
			  System.out.println("User details has been Deleted successfully"); break; 
		  } 
		}
		 
		 
	}
}
