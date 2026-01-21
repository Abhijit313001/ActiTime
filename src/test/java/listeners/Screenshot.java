package listeners;

import java.io.File;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import basetest.BaseTest;

public class Screenshot implements ITestListener{

	public WebDriver driver;
	@Override
	public void onTestFailure(ITestResult result) {
		
		if(result.getStatus()==2)
			Reporter.log("TestCase Failed,true");
		
		TakesScreenshot ts = (TakesScreenshot)BaseTest.driver;
		File fileSrc = ts.getScreenshotAs(OutputType.FILE);
		
		String methodName = result.getName();
		Date dateTime = Calendar.getInstance().getTime();
		String time = dateTime.toString().replaceAll(":","-");
		
		try {
			FileHandler.copy(fileSrc,new File("./failedscreenshot/"+ " " +  methodName + time+ ".png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
