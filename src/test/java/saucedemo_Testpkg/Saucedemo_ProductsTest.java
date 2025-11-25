package saucedemo_Testpkg;

import org.testng.annotations.Test;

import saucedemo_basepkg.Saucedemo_BaseClass;
import saucedemo_pagepkg.Saucedemo_Loginpage;
import saucedemo_pagepkg.Saucedemo_Products;

public class Saucedemo_ProductsTest extends Saucedemo_BaseClass{
	Saucedemo_Loginpage lp;
	Saucedemo_Products pro;
	
	@Test
	public void verifyProducts() throws InterruptedException{
		lp=new Saucedemo_Loginpage(driver);
		pro=new Saucedemo_Products(driver);
		Thread.sleep(2000);
		lp.setValues("standard_user", "secret_sauce");
		lp.clickButton();
		pro.getProducts();
		
		
	}	

}
