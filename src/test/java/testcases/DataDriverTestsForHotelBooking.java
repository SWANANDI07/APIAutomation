package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseclass.BaseClass;
import pages.HotelBookingPage;
import utils.DataProviders;

public class DataDriverTestsForHotelBooking extends BaseClass{
	
	@Test(dataProvider ="HotelBooking",dataProviderClass = DataProviders.class)
	public void dataDriverTest(String firstName,String lastName,String email,String number,String RoomType,String guests,String checkin,String checkout,String price,String freePickup,String guestRating,String location, String message,String exp) throws InterruptedException {
		
		HotelBookingPage hbp= new HotelBookingPage(driver);
		
		hbp.enterFirstName(firstName);
		hbp.enterLastName(lastName);
		hbp.enterEmail(email);
		hbp.enterPhoneNumber(number);
		hbp.selectRoomType(RoomType);
		hbp.enterGuestNum(guests);
		hbp.enterDateCheckIn(checkin);
		hbp.enterDateCheckOut(checkout);
		if(freePickup.equalsIgnoreCase("Yes")) {
			hbp.clickFreePickup();
		}
		hbp.selectGuestRating(guestRating);
		hbp.selectLocation(location);
		
		hbp.enterMessage(message);
		
		hbp.clickSubmit();
		
		String actual = "Fail"; 
		String result = hbp.getYourDetails();
		if(result.equals("Your Details:")) {
			actual = "Pass";
		}
		Assert.assertEquals(actual, exp);
		Thread.sleep(3000);
	}
}
