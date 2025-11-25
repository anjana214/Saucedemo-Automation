package saucedemo_pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Saucedemo_FillandContinuepage {
	WebDriver driver;
	@FindBy(name="firstName") WebElement firstname;
	@FindBy(name="lastName")  WebElement lastname;
	@FindBy(name="postalCode") WebElement postalcode;
	@FindBy(name="continue")  WebElement continueButton;
	@FindBy(name="finish")  WebElement finishButton;
	
	public Saucedemo_FillandContinuepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void fillvalues() throws InterruptedException{
		 String fname = "Arya";
		 String lname = "Lakshmi";
		 String pcode = "987654";
		 
		 firstname.sendKeys(fname);
		 lastname.sendKeys(lname);
		 postalcode.sendKeys(pcode);
		 continueButton.click();
		 Thread.sleep(2000);
		 finishButton.click();
		 
	}
	
/*	public void clickContinue() {
		continueButton.click();
	}
	
	public void clickFinish() {
		finishButton.click();
	} */
}
