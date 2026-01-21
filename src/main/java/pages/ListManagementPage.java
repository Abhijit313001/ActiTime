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


public class ListManagementPage extends BasePage implements Autoconstant {

	public WebDriver driver;
	
	@FindBy(xpath="//span[text()='Types of Work']")
	private WebElement typesOfWorkButton;
	
	@FindBy(xpath="//div[text()='New Type']/..")
	private WebElement typesOfWorkAddButton;
	
	@FindBy(xpath="//div[contains(@class,'DraggableListItem-i')]//span[contains(@class,'nameColumn')]")
	private List<WebElement> typesOfWorkList;
	
	@FindBy(xpath = "//*[name()='svg' and @class='components-Modal-closeIcon--KQNmTbOj']")
	private WebElement closeIcon;
	
	@FindBy(xpath="//span[text()='Leave Types']")
	private WebElement leaveTypesButton;
	
	@FindBy(xpath="//div[text()='New Type']/..")
	private WebElement leaveTypesNewTypeButton;
	
	@FindBy(xpath="//div[@class=\"components-DraggableList-items--D4RBEyNF\"]//div[contains(@class,\"DraggableListItem-draggable\")]")
	private List<WebElement> leaveTypesList;
	
	@FindBy(xpath="//span[text()='ASSIGNMENT']/../../../../../..//div[@data-for='itemListPageTooltip']")
	private WebElement deleteToolTip;

	@FindBy(xpath="//span[text()='Delete']/../..")
	private WebElement deleteButton;
	
	@FindBy(xpath="//button[text()='OK, Delete']")
	private WebElement confirmDeleteButton;
	
	@FindBy(xpath="//span[text()='PERSONAL LEAVE']/../../../../../..//div[@data-for=\"itemListPageTooltip\"]")
	private WebElement deleteToolTipLeaveClick;
	
	@FindBy(xpath="//span[text()='Delete']/..")
	private WebElement leaveDeleteButton;
	
	@FindBy(xpath="//button[text()='OK, Delete']")
	private WebElement confirmDeleteLeaveType;
	
	public ListManagementPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	public void typesOfWorkLink() 
	{
		waitElementVisibility(driver, typesOfWorkButton);
		javascriptClick(driver, typesOfWorkButton);
	}
	
	public void typesOfWorkAddButton() 
	{
		waitElementVisibility(driver, typesOfWorkAddButton);
		javascriptClick(driver, typesOfWorkAddButton);
	}
	
	public void validateTypesOfWorkAdded(String typesOfWorkName)
	{
		Assert.assertTrue(typesOfWorkList.stream().anyMatch(e->e.getText().contains(typesOfWorkName)), 
				"WorkName Not Added: " + typesOfWorkName);
		Reporter.log("Work Added:- "+ typesOfWorkName,true);
		
	}
	
	public void validateEditedWorkType(String typesOfWorkName)
	{
		Assert.assertTrue(typesOfWorkList.stream().anyMatch(w->w.getText().equals(typesOfWorkName)),
				"Work not Edited"+  typesOfWorkName);
		Reporter.log("Work is Edited- " + typesOfWorkName,true);
	}
	
	public void validateWorkTypeDeleted(String workType)
	{
		Assert.assertTrue(typesOfWorkList.stream().map(m->m.getText()).noneMatch(m->m.equals(workType)),
				"Work Not Deleted" + workType);
		Reporter.log("Work is Deleted:- " + workType, true);
	}
	
	public void deleteWorkType()
	{
		waitElementClickable(driver, deleteToolTip);
		deleteToolTip.click();
		waitElementClickable(driver, deleteButton);
		deleteButton.click();
		waitElementClickable(driver, confirmDeleteButton);
		confirmDeleteButton.click();
	}
	
	
	public void leaveTypesMethod()
	{
		waitElementVisibility(driver, leaveTypesButton);
		javascriptClick(driver, leaveTypesButton);
	}
	
	public void leaveTypesNewTypeMethod()
	{
		waitElementVisibility(driver, leaveTypesNewTypeButton);
		leaveTypesNewTypeButton.click();
	}
	
	public void ValidateLeaveTypesAdded(String leaveName)
	{
		Assert.assertTrue(leaveTypesList.stream().anyMatch(l->l.getText().contains(leaveName)),
				"Leave Not added:- "+ leaveName);
		Reporter.log("Leave Added: " + leaveName, true);
	}	
	
	public void validateEditedLeaveType(String editedLeaveTypeName)
	{
		Assert.assertTrue(leaveTypesList.stream().anyMatch(l->l.getText().contains(editedLeaveTypeName)),
				"Leave Not Edited:- "+ editedLeaveTypeName);
		Reporter.log("Leave Edited:- " + editedLeaveTypeName, true);
	}
	
	public void deleteleaveType()
	{
		waitElementClickable(driver, deleteToolTipLeaveClick);
		deleteToolTipLeaveClick.click();
		waitElementClickable(driver,leaveDeleteButton );
		leaveDeleteButton.click();
		waitElementClickable(driver, confirmDeleteLeaveType);
		confirmDeleteLeaveType.click();
	}
	
	public void validateLeaveTypeDeleted(String leaveTypename)
	{
		Assert.assertTrue(leaveTypesList.stream().noneMatch(m->m.getText().equals(leaveTypename)),
				"Leave Not Deleted" + leaveTypename);
		Reporter.log("Leave is Deleted:- " + leaveTypename, true);
	}
	public void closeIconMethod() throws InterruptedException
	{
		Thread.sleep(3000);
		closeIcon.click();
	}
	
}
