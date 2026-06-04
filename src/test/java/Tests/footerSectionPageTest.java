package Tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.footerSectionPage;
import base.BaseTest;

public class footerSectionPageTest extends BaseTest{


	@Test
	public void testTermsAndCondition() {

		footerSectionPage home = new footerSectionPage(driver);

		home.clickTermsAndCondition();

		Assert.assertTrue(driver.getCurrentUrl().contains("/terms-and-conditions"));

		System.out.println(driver.getCurrentUrl());
	}


	@Test
	public void testPrivacyAndPolicy() {

		footerSectionPage home = new footerSectionPage(driver);

		home.clickPrivacyAndPolicy();

		Assert.assertTrue(driver.getCurrentUrl().contains("/privacy-policy"));

		System.out.println(driver.getCurrentUrl());
	}
	
	
	@Test
	public void testInstagramInSocialField() {
		
		footerSectionPage home = new footerSectionPage(driver);
		
		home.clickInstagram();
		
		home.openNewWindowHandle();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("instagram"));
		
		System.out.println(driver.getCurrentUrl());
	}
	
	
	
	@Test
	public void testFacebookInSocialField() {
		
		footerSectionPage home = new footerSectionPage(driver);
		
		home.clickFacebook();
		
		home.openNewWindowHandle();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("facebook"));
		
		System.out.println(driver.getCurrentUrl());
	}
	
	
	
	@Test
	public void testYoutubeInSocialField() {
		
		footerSectionPage home = new footerSectionPage(driver);
		
		home.clickYoutube();
		
		home.openNewWindowHandle();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("youtube"));
		
		System.out.println(driver.getCurrentUrl());
	}
	
	
	
	@Test
	public void testLinkedInSocialField() {
		
		footerSectionPage home = new footerSectionPage(driver);
		
		home.clickLinkedIn();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("linkedin"));
		
		System.out.println(driver.getCurrentUrl());
	}
}
