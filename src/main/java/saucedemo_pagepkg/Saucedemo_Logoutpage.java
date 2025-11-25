package saucedemo_pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Saucedemo_Logoutpage {
WebDriver driver;
@FindBy(name="back-to-products") WebElement BackHome;
@FindBy(id="react-burger-menu-btn") WebElement MenuIcon;
@FindBy(id="logout_sidebar_link") WebElement logoutBtn;

public Saucedemo_Logoutpage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void logout() {
	BackHome.click();
	MenuIcon.click();
	logoutBtn.click();
}
/*public void menu() {
	MenuIcon.click();
}
public void logoutButton() {
	logoutBtn.click();
} */
}
