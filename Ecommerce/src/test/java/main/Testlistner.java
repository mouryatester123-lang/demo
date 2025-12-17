package main;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Testlistner implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("teststart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("testsucess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("testfailure");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("testskipped");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("ontestfailed with time out");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("on Start");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("on Finshih");
	}

}
