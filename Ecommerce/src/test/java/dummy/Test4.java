package dummy;

import org.testng.Assert;
import org.testng.annotations.Test;

import retry.retry;

public class Test4 {
	 @Test
	    public void testCase1() {
	       System.out.println("trust");
	    }

	    @Test(groups ={"smoke"} ,retryAnalyzer =retry.class)
	    public void testCase2() {
	    	System.out.println("crack interview");// FAIL
	    }

	    @Test(groups= {"smoke"})
	    public void testCase3() {
	    	System.out.println("defintly"); // PASS
	    }
}
