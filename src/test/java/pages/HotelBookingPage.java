package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utils.ReusableMethods;

public class HotelBookingPage extends BasePage{
	
	//constructor
	ReusableMethods rm;
	public HotelBookingPage(WebDriver driver) {
		super(driver);
		rm = new ReusableMethods(driver);
	}
	
	//locators
	@FindBy(id ="firstName")
	WebElement inpFirstname;
	
	@FindBy(id ="lastName")
	WebElement inpLastname;
	
	@FindBy(id ="email")
	WebElement inpEmail;
	
	@FindBy(id ="phone")
	WebElement inpPhone;
	
	@FindBy(name ="Room Type")
	WebElement selRoomType;
	
	@FindBy(id ="guest")
	WebElement inpGuest;
	
	@FindBy(id ="checkIn")
	WebElement inpCheckin;
	
	@FindBy(id ="checkOut")
	WebElement inpCheckout;
	
	@FindBy(id ="myRange")
	WebElement dragRange;
	
	@FindBy(id ="yes")
	WebElement radioYes;
	
	@FindBy(name ="Rating")
	WebElement selRating;
	
	@FindBy(name ="location")
	WebElement selLocation;
	
	@FindBy(id ="message")
	WebElement inpMessage;
	
	@FindBy(id ="submit")
	WebElement btnSubmit;
	
	@FindBy(id ="nameError")
	WebElement txtnameError;	
	
	@FindBy(id ="emailError")
	WebElement txtEmailError;
	
	@FindBy(id ="phoneError")
	WebElement txtPhoneError;
	
	@FindBy(xpath ="//h3[text()='Your Details:']")
	WebElement txtDetails;
	
	//Action methods
	
	public void enterFirstName(String data) {
		rm.input(inpFirstname, data);
	}
	
	public void enterLastName(String data) {
		rm.input(inpLastname, data);
	}
	
	public void enterEmail(String data) {
		rm.input(inpEmail, data);
	}
	
	public void enterPhoneNumber(String data) {
		rm.input(inpPhone, data);
	}
	
	public void selectRoomType(String data) {
		rm.handleSelect(selRoomType, "visible", data);
	}
	
	public void enterGuestNum(String data) {
		rm.input(inpGuest, data);
	}
	
	public void enterDateCheckIn(String data) {
		rm.input(inpCheckin, data);
	}
	
	public void enterDateCheckOut(String data) {
		rm.input(inpCheckout, data);
	}
	
	public void clickFreePickup() {
		rm.click(radioYes);
	}
	
	public void selectGuestRating(String data) {
		rm.handleSelect(selRating, "visible", data);
	}
	
	public void selectLocation(String data) {
		rm.handleSelect(selLocation, "visible", data);
	}
	
	public void enterMessage(String data) {
	   rm.input(inpMessage,data);
	}
	
	public String getNameErrorMessage() {
		return rm.getText(txtnameError);
	}
	
	
	public String getEmailErrorMessage() {
		return rm.getText(txtEmailError);
	}
	
	public String getPhoneErrorMessage() {
		return rm.getText(txtPhoneError);
	} 
	public String getYourDetails() {
		return rm.getText(txtDetails);
	}
	
	
	public void clickSubmit() {
		rm.click(btnSubmit);
	}
}
