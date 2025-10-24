package com.qc.pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WrapsElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

  public class HomePage {
	  
	  WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id= "hlogout")
	WebElement logoutBtn;
	
	public boolean verifyHomePage() {
		String actResult = driver.getTitle();
		String expResult = "Queue Codes | Dashboard";
		return actResult.equals(expResult);
		
		}
	public void doLogout() {
		logoutBtn.click();
	}

}
