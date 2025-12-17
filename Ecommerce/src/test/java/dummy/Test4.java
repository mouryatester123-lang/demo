package dummy;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test4 {
	 @Test
	    public void testCase1() {
	        Assert.assertTrue(true); // PASS
	    }

	    @Test
	    public void testCase2() {
	        Assert.assertTrue(false); // FAIL
	    }

	    @Test
	    public void testCase3() {
	        Assert.assertEquals("hello", "hello"); // PASS
	    }
}
