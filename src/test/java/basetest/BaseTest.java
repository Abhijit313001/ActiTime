package basetest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import autoconstant.Autoconstant;
import basepage.BasePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.CreateCustomerPage;
import pages.CreateLeaveTypePage;
import pages.CreateTypeOfWork;
import pages.DeleteCustomer;
import pages.EditCustomerDetailsPage;
import pages.HomePage;
import pages.ListManagementPage;
import pages.TaskPage;
import pages.UserListPage;

public class BaseTest extends BasePage implements Autoconstant  {

	public static WebDriver driver;
	public HomePage homePage;
	public TaskPage taskpage;
	public CreateCustomerPage createCustomerPage ;
	public EditCustomerDetailsPage editcustomerDetails; 
	public DeleteCustomer deleteCustomer;
	public ListManagementPage listManagementPage;
	public CreateTypeOfWork createTypeOfWork;
	public CreateLeaveTypePage createLeaveTypePage ;
	public UserListPage userListPage ;
	
	@Parameters("browser")
	@BeforeClass
	public void setup(String browser) throws IOException
	{
		if(browser.equalsIgnoreCase("CHROME"))
		{
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("EDGE"))
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("FIREFOX"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		
		FileInputStream fis = new FileInputStream(properties_path);
		Properties properties = new Properties();
		properties.load(fis);
		driver.get(properties.getProperty("url"));	
		
	}
	
	@BeforeMethod
	public void objectIntialisation() throws IOException
	{
		homePage = new HomePage(driver);
		taskpage = new TaskPage(driver);
		createCustomerPage = new CreateCustomerPage(driver);
		editcustomerDetails = new EditCustomerDetailsPage(driver);
		deleteCustomer = new DeleteCustomer(driver);
		listManagementPage = new ListManagementPage(driver);
		createTypeOfWork = new CreateTypeOfWork(driver);
		createLeaveTypePage = new CreateLeaveTypePage(driver);
		userListPage = new UserListPage(driver);
	}
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}
}
