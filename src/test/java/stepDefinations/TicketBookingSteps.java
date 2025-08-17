package stepDefinations;

import java.util.List;

import org.testng.Assert;

import baseclass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.TicketBooking;
import utils.ReusableMethods;

public class TicketBookingSteps extends BaseClass{
	ReusableMethods rm;
	TicketBooking tbp;
	@Given("Open TicketBooking Form on browser")
	public void open_ticket_booking_form_on_browser() {
		logger.info("opening the ticket booking url on browser");
		setup();
	   driver.get("https://webapps.tekstac.com/TicketBooking/TicketBookingForm.html");
	   tbp = new TicketBooking(driver);
	   rm = new ReusableMethods(driver);
	}

	@Given("User filled all the data in from")
	public void user_filled_all_the_data_in_from(List<String> data) {
		logger.info("filling all the data in the from");
	     tbp.insertFrom(data.get(0));
	     tbp.insertTo(data.get(1));
	     tbp.insertBoarding(data.get(2));
	     tbp.insertDropping(data.get(3));
	     tbp.insertDate(data.get(4));
	     tbp.selectTime(data.get(5));
	     tbp.selectBusType(data.get(6));
	     tbp.insertName(data.get(7));
	     tbp.insertPhoneNumber(data.get(8));
	     tbp.chooseGender(data.get(9));
	     tbp.selectCountry(data.get(10));
	     tbp.insertAddress(data.get(11));
	}

	@When("User should click on submit")
	public void user_should_click_on_submit() {
		logger.info("clicking on the submit");
	    tbp.clickSubmit();
	}

	@Then("User should see details")
	public void user_should_see_details() {
		logger.info("validating that form is submitted or not");
	  String exp = "Your Details:";
	  String res = tbp.getYourDetails();
	  
	  Assert.assertEquals(exp, res);
	  tearDown();
	}
	
	@Given("User filled all the data in from except number should be less than ten")
	public void user_filled_all_the_data_in_from_except_number_should_be_less_than(List<String> data) {
		logger.info("filling all the data in the from except number should be less than ten");
		tbp.insertFrom(data.get(0));
	     tbp.insertTo(data.get(1));
	     tbp.insertBoarding(data.get(2));
	     tbp.insertDropping(data.get(3));
	     tbp.insertDate(data.get(4));
	     tbp.selectTime(data.get(5));
	     tbp.selectBusType(data.get(6));
	     tbp.insertName(data.get(7));
	     tbp.insertPhoneNumber(data.get(8));
	     tbp.chooseGender(data.get(9));
	     tbp.selectCountry(data.get(10));
	     tbp.insertAddress(data.get(11));
	}
	
	@Then("User should not see details and see one error message")
	public void user_should_not_see_details_and_see_one_error_message() {
		logger.info("user should not see the details");
		 String exp = "";
		  String res = tbp.getYourDetails();
		  if(!exp.equals(res)) {
			  rm.captureScreenShot("invlaid_phone");
		  }
		  tearDown();
		  Assert.assertEquals(exp, res);
		  
	}

}
