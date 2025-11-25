package saucedemo_Testpkg;

import org.testng.annotations.Test;

import saucedemo_basepkg.Saucedemo_BaseClass;
import saucedemo_pagepkg.Saucedemo_Checkoutpage;
import saucedemo_pagepkg.Saucedemo_Loginpage;
import saucedemo_pagepkg.Saucedemo_Products;

public class Saucedemo_CheckoutTest extends Saucedemo_BaseClass {
	Saucedemo_Loginpage lp;
	Saucedemo_Products pro;
	Saucedemo_Checkoutpage chkt;

	
	@Test
	public void verifyProducts() throws InterruptedException{
		lp=new Saucedemo_Loginpage(driver);
		pro=new Saucedemo_Products(driver);
		chkt=new Saucedemo_Checkoutpage(driver);
	
		
		
		Thread.sleep(2000);
		lp.setValues("standard_user", "secret_sauce");
		lp.clickButton();
		pro.getProducts();
		Thread.sleep(2000);
		chkt.checkout();

	
		
		
	}	
}
