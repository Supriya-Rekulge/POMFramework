package com.qc.pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WrapsElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
public LoginPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
}

@FindBy(id = "email")
WebElement emailLoc;

@FindBy(id = "password")
WebElement passLoc;

@FindBy(xpath = "//button[@id= 'submit']")
WebElement submitBtn;

public void enterEmail(String uName) {
	emailLoc.clear();
	emailLoc.sendKeys(uName);
	
}

public void enterPass(String uPass) {
	passLoc.clear();
	passLoc.sendKeys(uPass);
	
}

public void ClickOnLogin() {
	submitBtn.click();
}

public HomePage LoginwithData(String uName, String uPass) {
	enterEmail(uName);
	enterPass(uPass);
	ClickOnLogin();
	return new HomePage(driver);
}
}
