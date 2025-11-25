package saucedemo_Testpkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import saucedemo_basepkg.Saucedemo_BaseClass;
import saucedemo_pagepkg.Saucedemo_Loginpage;
import saucedemo_utilpkg.Saucedemo_Util;

public class Saucedemo_LoginTest extends Saucedemo_BaseClass{
	@Test
	public void verifyloginwithvalidcred() throws InterruptedException, IOException
	{
		test=extent.createTest("login");
		Saucedemo_Loginpage p1= new Saucedemo_Loginpage (driver);
		String xl ="C:\\AUTOMATION\\SELENIUM\\Saucedemo Login.xlsx";

		String Sheet="Sheet1";
		int rowCount = Saucedemo_Util.getRowCount(xl, Sheet);
		System.out.println(rowCount);

		for(int i = 1; i <= rowCount;i++ ) {
			int cellCount = Saucedemo_Util.getCellCount(xl, Sheet, i); 
			System.out.println("Cell Count: "+cellCount);

			for (int j = 0; j<cellCount; j += 2) {  
				String userName = Saucedemo_Util.getCellValue(xl, Sheet, i, 0);
				System.out.println("UserName = " + userName);

				String pwd =Saucedemo_Util.getCellValue(xl, Sheet, i, 1);
				System.out.println("Password = "+ pwd);
				
				String exp=Saucedemo_Util.getCellValue(xl, Sheet, i, 2);
				
				p1.setValues(userName, pwd);

				p1.clickButton();
				
			
				String currentUrl= driver.getCurrentUrl();
				if(currentUrl.equals("https://www.saucedemo.com/inventory.html")) {
					if(exp.equalsIgnoreCase("pass")) {
					System.out.println("Login passed");
					test.log(Status.PASS, "Login successful for user: "+userName);
					Thread.sleep(1000);
					driver.get(url);
					
				}else {
					System.out.println("Login should have failed but passed ");
					test.log(Status.FAIL, "Unexpected pass for user: "+userName);
					String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
					test.addScreenCaptureFromPath(screenshotPath);	
				}
				Thread.sleep(1000);
				driver.get(url);
		} else {
			WebElement msg = p1.error_msg();
			if(msg.isDisplayed() && exp.equalsIgnoreCase("fail")) {
				System.out.println("Login failed as expected" );
				test.log(Status.PASS, "Login failed correctly for user: " + userName);
			}else {
				System.out.println("Login failed unexpectedly");
				test.log(Status.FAIL, "Unexpected failure for user: " + userName);
				String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
				test.addScreenCaptureFromPath(screenshotPath);
				}
			driver.get(url);
			}
		}
	}
	}
}
