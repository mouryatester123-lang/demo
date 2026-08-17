package dummy;

import org.testng.Assert;
import org.testng.annotations.Test;

public class failedtest {
	
	@Test(groups={"smoke"})
	public void test1() {
		System.out.println("hello");
		
	}
	
	@Test(groups= {"regression"})
	public void test2() {
		System.out.println("hii");
		
	}
	@Test(groups= {"sanity"})
	public void test3() {
		System.out.println("heyy");
		
	}
	@Test(groups={"smoke"})
	public void test4() {
		
		System.out.println("hwo");
	}
	
	@Test(groups= {"smoke"})
	public void test6() {
		System.out.println("how");
		
	}
	
	
	
	

}
