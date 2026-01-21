package testcases;


import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import basetest.BaseTest;
import pages.LoginPage;
import testdata.ExcelLibrary;


public class TC2_Create_Edit_DeleteWorkType extends BaseTest {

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
	public void create_Work() throws InterruptedException, IOException
	{
		
		//Navigated to Home page Validation 
		homePage.homePageNavigation();
		
		//Click on List management Button
		homePage.listManagementLinkMethod();
		
		//click On Types Of Work Link
		listManagementPage.typesOfWorkLink();
		
		//Click on New Type Button 
		listManagementPage.typesOfWorkAddButton();
		
		//add new work type and save
		
		createTypeOfWork.addNewWorkMethod();
		
		Thread.sleep(3000);
		//validate work is added or not
		listManagementPage.validateTypesOfWorkAdded(createTypeOfWork.typesOfWorkName);
	}
	@Test(dependsOnMethods = "create_Work")
	public void edit_Work() throws InterruptedException, IOException
	{
		//RE-INITIALISE WORK NAME
		createTypeOfWork.typesOfWorkName = ExcelLibrary.getStringValueFromCell("worktype", 1, 0);
		
		//Edit Work
		createTypeOfWork.editWork(createTypeOfWork.typesOfWorkName);
		
		//Validate Work Edited
		Thread.sleep(2000);
		listManagementPage.validateEditedWorkType(createTypeOfWork.typesOfWorkName);
		
	}
	
	@Test(dependsOnMethods = "edit_Work")
	public void delete_Work() throws InterruptedException, IOException
	{
		//Delete Work
		listManagementPage.deleteWorkType();
		
		Thread.sleep(2000);
		//Validate Work got Deleted
		createTypeOfWork.typesOfWorkName = ExcelLibrary.getStringValueFromCell("worktype", 1, 0);
		listManagementPage.validateWorkTypeDeleted(createTypeOfWork.typesOfWorkName);
		
		//Close List Management Page
		listManagementPage.closeIconMethod();
	}
	
	@Test(dependsOnMethods = "delete_Work")
	public void logout() {
		// LogoutMethod

		homePage.logoutMethod();
		// Logged Out from Actitime Validation

		Assert.assertEquals(driver.getCurrentUrl(), "https://online.actitime.com/it22/login.do", "Still Logged In");
		Reporter.log("Logged Out Successfully", true);
	}
	
}
