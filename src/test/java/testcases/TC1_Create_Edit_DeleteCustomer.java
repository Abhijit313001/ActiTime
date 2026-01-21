package testcases;

import java.io.IOException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import basetest.BaseTest;
import pages.LoginPage;
import testdata.ExcelLibrary;


public class TC1_Create_Edit_DeleteCustomer extends BaseTest {
	
	@Test
	public void login() throws IOException
	{
		LoginPage loginPage = new LoginPage(driver);
		loginPage.reDirectToApp();
		loginPage.loginMethod();
		
	}
	@Test(dependsOnMethods = "login")
	public void create_customer() throws InterruptedException, IOException {
		
		homePage.homePageNavigation();
		homePage.taskMethod();
		taskpage.addButtonMethod();
		taskpage.addCustomerMethod();
		
		// new customer details and save button
		createCustomerPage.customerDetails();
		
		Thread.sleep(3000);
		
		// validate if new customer got added or not
		taskpage.customerNameAddedValidation(createCustomerPage.customerName);
	}

	@Test(dependsOnMethods = "create_customer")
	public void edit_customer() throws InterruptedException, IOException {
		
		// re-initilaise customer name
		//	createCustomerPage.customerName = "Abhijit";
		
		createCustomerPage.customerName = ExcelLibrary.getStringValueFromCell("customer", 1, 0);
		// Edit Customer Method
		editcustomerDetails.editCustomerDetailsMethod(createCustomerPage.customerName);
		
		Thread.sleep(2000);
		
		// Customer Edit Validation
		taskpage.customerNameEditValidation(createCustomerPage.customerName);
	}

	@Test(dependsOnMethods = "edit_customer")
	public void delete_Customer() throws InterruptedException, IOException {
		
		// Delete Customer Method
		deleteCustomer.deleteCustomerDetailsMethod();
		
		Thread.sleep(4000);
		createCustomerPage.customerName = ExcelLibrary.getStringValueFromCell("customer", 1, 0);
		// Customer delete Validation
		taskpage.customerNameDeletedValidation(createCustomerPage.customerName);
	}
	
	@Test(dependsOnMethods = "delete_Customer")
	public void logout() {
		// LogoutMethod

		homePage.logoutMethod();
		
		// Logged Out from Actitime Validation
		Assert.assertEquals(driver.getCurrentUrl(), "https://online.actitime.com/it22/login.do", "Still Logged In");
		Reporter.log("Logged Out Successfully", true);
	}

}
