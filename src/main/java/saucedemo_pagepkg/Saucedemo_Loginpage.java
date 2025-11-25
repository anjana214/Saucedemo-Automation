package saucedemo_pagepkg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;




public class Saucedemo_Loginpage {
	
		WebDriver driver;
		@FindBy(name ="user-name")    WebElement username;
		@FindBy(name ="password")     WebElement password;
		@FindBy(name="login-button")  WebElement loginbutton;
		@FindBy(xpath="//*[@id=\"login_button_container\"]/div/form/div[3]") WebElement errormsg;
		
		public  Saucedemo_Loginpage(WebDriver driver) {
			PageFactory.initElements( driver,this); 	
		}

		public void setValues(String usrname,String pwd) {
			username.sendKeys(usrname);
			password.sendKeys(pwd);
		}
		public void clickButton() {
			loginbutton.click();
		}
	

		public WebElement error_msg() {
			return errormsg;
		}
}
