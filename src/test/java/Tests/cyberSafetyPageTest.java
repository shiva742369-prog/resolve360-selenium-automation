package Tests;

import java.util.List;


import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.cyberSafetyPage;
import base.BaseTest;

public class cyberSafetyPageTest extends BaseTest{

	@Test
	public void testCyberSafetyPage() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		Assert.assertTrue(driver.getCurrentUrl().contains("/cybersafety"));

		home.returnToHomePage();

		Assert.assertTrue(driver.getCurrentUrl().contains("#hero"));

	}



	@Test
	public void headerSectionTest() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		String[] urlValues = {"#hero", "#offerings", "#pricing", "#blogs", "/team", "#contact"};

		List<WebElement> headers = home.getAllElements();

		Assert.assertEquals(headers.size(), 6,"box count is incorrect");

		for (int i = 0; i < headers.size(); i++) {

			headers = home.getAllElements();

			headers.get(i).click();

			Assert.assertTrue(driver.getCurrentUrl().contains(urlValues[i]));

			driver.get("https://www.resolve360.in/cybersafety");

		}
	}

	@Test
	public void testPlayButton() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.switchToIframe();

		//Play the video
		home.clickPlayButton();

		String labelAttributes = home.getPlayButtonAttribute();

		Assert.assertEquals(labelAttributes, "Pause");

		//Pause the video
		home.clickPlayButton();

		String labelAttribute = home.getPlayButtonAttribute();

		Assert.assertEquals(labelAttribute, "Play");

	}


	@Test
	public void testSpeakerButton() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.switchToIframe();

		//Mute the speaker button
		home.clickSpeakerButton();

		String labelAttributes = home.getSpeakerButtonAttribute();

		Assert.assertEquals(labelAttributes, "true");

		//UnMute the speaker button
		home.clickSpeakerButton();

		String labelAttribute = home.getSpeakerButtonAttribute();

		Assert.assertEquals(labelAttribute, "false");

	}

	@Test
	public void testVardhmanGroupNextButton() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.clickVardhmanGroupNextButton();

		Boolean buttonIsEnable = home.checkVardhmanGroupBackButtonIsEnable();

		Assert.assertTrue(buttonIsEnable);

	}


	@Test
	public void testPersonaNextAndPrevArrow() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.clickPersonaNextArrow();

		home.clickPersonaPrevArrow();
	}


	@Test
	public void testOurOfferingHoverMethod() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.clickOurOffering();

		List<WebElement> boxes = home.getAllBoxElmenetsInOurOfferingField();

		System.out.println("Box count " + boxes.size());

		for (WebElement box : boxes) {

			String before = box.getCssValue("transform");

			home.mouseHoverMethod(box);

			String after = box.getCssValue("transform");

			Assert.assertNotEquals(before, after);
		}
	}


	@Test
	public void testQCyberShieldFieeld() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.clickSubscriptionPlan();

		home.clickQCyberShieldButton();

		home.openNewWindowHandle();

		Assert.assertTrue(driver.getCurrentUrl().contains("https://app.resolve360.in/"),"url not match");


	}


	@Test
	public void testBlogsVlogsButton() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.clickBlogsVlogsHeaderSection();

		home.clickBlogsVlogsButton();

		Assert.assertTrue(driver.getCurrentUrl().contains("https://www.resolve360.in/blogs-cybersafety"));

		System.out.println(driver.getCurrentUrl());

	}


	@Test
	public void clickSubscribeQCyberShieldButton() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		home.clickBlogsVlogsHeaderSection();

		home.clickSubscribeQCyberShieldButton();

		Assert.assertTrue(driver.getCurrentUrl().contains("https://www.resolve360.in/cybersafety#pricing"));

		System.out.println(driver.getCurrentUrl());
	}


	@Test
	public void testMouseHoverMethod() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		List<WebElement> boxes = home.getAllElmenetBoxes();

		System.out.println("Total Box Count "+ boxes.size());

		for (WebElement box : boxes) {

			String before = box.getCssValue("transform");

			home.mouseHoverMethod(box);

			String after = box.getCssValue("transform");

			Assert.assertNotEquals(before, after);
		}
	}


	@Test
	public void testNavigateToLoanAndLawyerBoxField() {

		cyberSafetyPage home = new cyberSafetyPage(driver);

		home.navigateToCyberPage();

		String[] urlValues = {"/settlement", "/neolawyer"};

		List<WebElement> boxes = home.getAllElmenetBoxes();

		Assert.assertEquals(boxes.size(), 2,"box count is incorrect");

		for (int i = 0; i < boxes.size(); i++) {

			boxes = home.getAllElmenetBoxes();

			WebElement box = boxes.get(i);

			home.javaScriptMethodAndWaitMethod(box);


			Assert.assertTrue(driver.getCurrentUrl().contains(urlValues[i]));

			driver.get("https://www.resolve360.in/cybersafety");

		}
	}

}
