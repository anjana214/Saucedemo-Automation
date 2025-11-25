package saucedemo_pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Saucedemo_Products {
	WebDriver driver;
	@FindBy(className ="inventory_item_name")           List<WebElement >products;
	@FindBy(xpath="//button[text()=\"Add to cart\"]")   List<WebElement> productsAdd;
	


public Saucedemo_Products(WebDriver driver) {
PageFactory.initElements(driver, this);
	}
	public void getProducts() {
		for(WebElement items:products) {
			System.out.println(items.getText());
			
			for(WebElement Cart:productsAdd) {
				Cart.click();
				}
		}
	}
	

}
