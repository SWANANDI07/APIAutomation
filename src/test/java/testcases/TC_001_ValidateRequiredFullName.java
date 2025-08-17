package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseclass.BaseClass;
import pages.HotelBookingPage;


public class TC_001_ValidateRequiredFullName extends BaseClass{
	
	@Test
	public void validaterequiredfullname() {
		HotelBookingPage hbp= new HotelBookingPage(driver);
		
		hbp.enterFirstName("");
		hbp.clickSubmit();
		
		
		String errorMsg = hbp.getNameErrorMessage();	
		
		Assert.assertEquals(errorMsg, "Please enter your name.");
		
	} 
}
