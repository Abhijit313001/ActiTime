package testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import basetest.BaseTest;
import pages.LoginPage;
import testdata.ExcelLibrary;


public class TC3_Create_Edit_DeleteLeave extends BaseTest
{
	@Test
	public void login() throws IOException
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://online.actitime.com/it22/login.do",
				"Not navigated to login page");
		Reporter.log("Navigated to Login Page",true);
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginMethod();
		
	}
	@Test(dependsOnMethods = "login")
	public void create_Leave() throws InterruptedException, IOException {

		homePage.homePageNavigation();
		homePage.listManagementLinkMethod();
		listManagementPage.leaveTypesMethod();
		
		listManagementPage.leaveTypesNewTypeMethod();
		
		// create new leaves type and click on save button
		createLeaveTypePage.newLeaveTypeMethod();
		
		Thread.sleep(3000);
		
		listManagementPage.ValidateLeaveTypesAdded(createLeaveTypePage.leaveTypeName);
	}
	
	@Test(dependsOnMethods = "create_Leave")
	public void edit_Leave() throws InterruptedException, IOException 
	{
		createLeaveTypePage.leaveTypeName = ExcelLibrary.getStringValueFromCell("leavetype", 1, 0);
		
		// Edit Leave
		createLeaveTypePage.editLeave(createLeaveTypePage.leaveTypeName);
		
		// Validate Leave Edited
		Thread.sleep(3000);
		
		listManagementPage.validateEditedLeaveType(createLeaveTypePage.leaveTypeName);
	}
	
	@Test(dependsOnMethods = "edit_Leave")
	public void delete_Leave() throws InterruptedException, IOException {
		// Delete Leave
		listManagementPage.deleteleaveType();
		
		Thread.sleep(2000);
		
		createLeaveTypePage.leaveTypeName = ExcelLibrary.getStringValueFromCell("leavetype", 1, 0);
		// Validate Leave got Deleted
		listManagementPage.validateLeaveTypeDeleted(createLeaveTypePage.leaveTypeName);
		
		// List Management Close Method
		listManagementPage.closeIconMethod();
	}
	
	@Test(dependsOnMethods = "delete_Leave")
	public void logout() {
		// LogoutMethod

		homePage.logoutMethod();
		// Logged Out from Actitime Validation

		Assert.assertEquals(driver.getCurrentUrl(), "https://online.actitime.com/it22/login.do", "Still Logged In");
		Reporter.log("Logged Out Successfully", true);
	}

}
