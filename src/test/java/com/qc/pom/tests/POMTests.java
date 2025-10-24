package com.qc.pom.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qc.pom.pages.HomePage;
import com.qc.pom.pages.LoginPage;

public class POMTests extends BaseIntegration{
	
	
	@Test
	public void doLogin() {
		LoginPage login = new LoginPage(driver);
		HomePage home = login.LoginwithData("queuecodes@gmail.com", "123456");
		Assert.assertTrue(home.verifyHomePage());
		home.doLogout();
	}

}
