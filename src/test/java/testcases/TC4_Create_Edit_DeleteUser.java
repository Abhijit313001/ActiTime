package testcases;


import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import basetest.BaseTest;
import pages.AddUserPage;
import pages.LoginPage;


public class TC4_Create_Edit_DeleteUser extends BaseTest {
	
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
	public void create_User() throws InterruptedException, IOException
	{
		homePage.homePageNavigation();

		//click on users button
		homePage.usersLinkMethod();

		//click on new users button 
		userListPage.newUserMethod();

		//add new user and click on save and send invitations button and click on confirm close button
		AddUserPage addUserPage = new AddUserPage(driver);
		addUserPage.addUserMethod();

		Thread.sleep(3000);
		userListPage.validateUserAdded();
	}
	@Test(dependsOnMethods = "create_User")

	public void edit_User() throws InterruptedException, IOException
	{
		userListPage.editUser();

		Thread.sleep(4000);
		userListPage.validateEditedUserDetails();
	}

	@Test(dependsOnMethods = "edit_User")
	public void delete_User() throws InterruptedException, IOException
	{
		//Delete User
		userListPage.deleteUser();

		//Validate user got deleted
		userListPage.validateDeletedUserDetails();
	}
	@Test(dependsOnMethods = "delete_User")
	public void logout() {
		// LogoutMethod

		homePage.logoutMethod();
		// Logged Out from Actitime Validation

		Assert.assertEquals(driver.getCurrentUrl(), "https://online.actitime.com/it22/login.do", "Still Logged In");
		Reporter.log("Logged Out Successfully", true);
	}
	
}
