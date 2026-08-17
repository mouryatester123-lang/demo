package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class retry  implements IRetryAnalyzer{
	
	int count=0;
	int maxrecount=3;
	
	public boolean retry(ITestResult result) {
		
		if(count<maxrecount) {
		     count++;
			 return true;
		}
		return false;
	}

}
