package main;

import org.testng.annotations.DataProvider;

public class datapassing {
@DataProvider
	public  Object[][] logindata() {
		return new Object[][]{
		{"Admin", "admin123"},
		{"Admin", "admin123"},
		{"Admin", "admin12"}

	};
	

}
}
