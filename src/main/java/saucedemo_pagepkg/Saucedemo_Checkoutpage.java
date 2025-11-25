package saucedemo_pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Saucedemo_Checkoutpage {
WebDriver driver;
@FindBy(className = "shopping_cart_link") List<WebElement>cartIcon;
@FindBy(id = "checkout") List<WebElement>CheckoutButton;

public Saucedemo_Checkoutpage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void checkout() {
	for(WebElement checkoutitems:cartIcon) {
	checkoutitems.click();
	
	for(WebElement clickCheckout: CheckoutButton) {
		clickCheckout.click();
	}	

}
}
}

