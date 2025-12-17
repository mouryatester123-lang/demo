package parallelexecution;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("on test start");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("on test success");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("on test failure");
		//System.out.println(result.getTestContext().getName()+" "+result.getMethod().getMethodName());
		//failedtakeScreenshot(result.getTestContext().getName()+"_"+result.getMethod().getMethodName()+".jpg");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("on test skipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("on test start");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("on test Finish");
	}

	
	
}
