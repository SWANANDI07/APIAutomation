package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseclass.BaseClass;
import pages.HotelBookingPage;

public class TC_002_ValidateRequiredEmail extends BaseClass{
	
	@Test
	public void validateRequiredEmail() {
		HotelBookingPage hbp = new HotelBookingPage(driver);
		hbp.enterEmail("");
		hbp.clickSubmit();
		
		String res = hbp.getEmailErrorMessage();
		Assert.assertEquals(res,"Please enter your email.");
	}
}
