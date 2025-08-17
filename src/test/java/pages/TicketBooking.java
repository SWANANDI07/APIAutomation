package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utils.ReusableMethods;

public class TicketBooking extends BasePage{
	ReusableMethods rm;
	//constructor
	public TicketBooking(WebDriver driver) {
		super(driver);
		rm = new ReusableMethods(driver);
	}
	
	//locators
	@FindBy(id = "from")
	WebElement inputFrom;
	
	@FindBy(id = "to")
	WebElement inputTo;
	
	@FindBy(id ="boarding")
	WebElement inputBoarding;
	
	@FindBy(id ="dropping")
	WebElement inputDropping;
	
	@FindBy(id ="date")
	WebElement inputDate;
	
	@FindBy(id ="Time")
	WebElement selTime;
	
	@FindBy(id ="bus")
	WebElement selBusType;
	
	@FindBy(id ="name")
	WebElement inputName;
	
	@FindBy(id ="phone")
	WebElement inputPhoneNumber;
	
	@FindBy(id ="male")
	WebElement radioBtnMale;
	
	@FindBy(id ="female")
	WebElement radioBtnFemale;
	
	@FindBy(id ="other")
	WebElement radioBtnOther;
	
	@FindBy(id ="country")
	WebElement selCountry;
	
	@FindBy(id ="address")
	WebElement inputAddress;
	
	@FindBy(id = "submit")
	WebElement btnSubmit;
	
	@FindBy(xpath = "//*[@id='output1']//h3")
	WebElement txtYourDetails;
	
	
	//Action methods
	public void insertFrom(String data) {
		rm.input(inputFrom, data);
	}
	
	public void insertTo(String data) {
		rm.input(inputTo, data);
	}
	
	public void insertBoarding(String data) {
		rm.input(inputBoarding, data);
	}
	
	public void insertDropping(String data) {
		rm.input(inputDropping, data);
	}
	
	public void insertDate(String data) {
		rm.input(inputDate, data);
	}
	
	public void selectTime(String data) {
		rm.handleSelect(selTime,"visible", data);
	}
	
	public void selectBusType(String data) {
		rm.handleSelect(selBusType,"visible", data);
	}
	
	public void insertName(String data) {
		rm.input(inputName, data);
	}
	
	public void insertPhoneNumber(String data) {
		rm.input(inputPhoneNumber, data);
	}
	
	public void chooseGender(String gender) {
		if(gender.equalsIgnoreCase("male")) {
			rm.click(radioBtnMale);
		}else if (gender.equalsIgnoreCase("female")){
			rm.click(radioBtnFemale);
		}else if (gender.equalsIgnoreCase("other")){
			rm.click(radioBtnOther);
		}
	}
	
	public void selectCountry(String data) {
		rm.handleSelect(selCountry,"visible", data);
	}
	
	public void insertAddress(String data) {
		rm.input(inputAddress, data);
	}
	
	public void clickSubmit() {
		rm.click(btnSubmit);
	}
	
	public String getYourDetails() {
		return rm.getText(txtYourDetails);
	}
}
