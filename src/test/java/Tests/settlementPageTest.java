package Tests;



import java.util.List;


import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.settlementPage;
import base.BaseTest;

public class settlementPageTest extends BaseTest{

	@Test
	public void headerSectionTest() {
		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		String[] urlValues = {"#protection", "#testimonials", "#partner-program", "/team", "#knowledge", "#get-started"};

		List<WebElement> headers = home.getAllElements();

		Assert.assertEquals(headers.size(), 6,"box count is incorrect");

		for (int i = 0; i < headers.size(); i++) {

			headers = home.getAllElements();

			headers.get(i).click();

			Assert.assertTrue(driver.getCurrentUrl().contains(urlValues[i]));

			driver.get("https://www.resolve360.in/settlement");

		}
	}


	@Test
	public void activeSlideTest() throws InterruptedException{

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		Thread.sleep(2000);

		String before = home.getActiveSlideText();

		Thread.sleep(3000);

		String after = home.getActiveSlideText();

		Assert.assertNotEquals(before, after);
	}

	@Test
	public void sliderButtonTest() {

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickSliderButton();

		Assert.assertTrue(driver.getCurrentUrl().contains("intake-form"),"slider button navigation failed");

	}

	@Test
	public void testFormSubmission() {

		settlementPage home = new settlementPage(driver);

		driver.get("https://www.resolve360.in/settlement#intake-form");

		home.fillIntakeForm("joseph Vijay", "100000", "chennai", "1234567890");

		home.clickSubmitButtonUsingKeyboard();

		String textMessage = home.getSuccessMessage();

		//validation
		Assert.assertTrue(textMessage.contains("Thank you"));

		System.out.println(textMessage);

	}

	@Test
	public void testWhatsappButton() {

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickSliderButton();

		home.clickWhatsappButton();

		home.openNewWindowHandle();

		Assert.assertTrue(driver.getCurrentUrl().contains("https://api.whatsapp.com/send"),"Url not Match");

		System.out.println(driver.getCurrentUrl());
	}

	@Test
	public void testHoverEffectInOurOffering() {

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickToOurOfferingPage();

		List<WebElement> boxes = home.getAllBoxElements();

		System.out.println("total boxes "+boxes.size());

		for (WebElement box : boxes) {

			//Before Hover
			String before = box.getCssValue("transform");

			home.hoverOnElement(box);

			//after Hover
			String after = box.getCssValue("transform");

			System.out.println("before "+before+" after "+after);

			//validation
			Assert.assertNotEquals(before, after);

		}
	}

	@Test
	public void testHoverEffectInSuccessStories() {

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickToSuccessStories();

		List<WebElement> boxes = home.getAllBoxesInSuccessStories();

		System.out.println("total boxes "+boxes.size());

		for (WebElement box : boxes) {

			//Before Hover
			String before = box.getCssValue("transform");

			home.hoverOnElement(box);

			//after Hover
			String after = box.getCssValue("transform");

			System.out.println("before "+before+" after "+after);

			//validation
			Assert.assertNotEquals(before, after);

		}
	}

	@Test
	public void testBecamePartner() {
		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickToPartnerProgram();

		home.clickToBecamePartnerButton();

		//validation
		Assert.assertTrue(driver.getCurrentUrl().contains("/referral"));

	}

	@Test
	public void testHoverOnBecomePartnerButton() {
		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickToPartnerProgram();

		WebElement button = home.testBecamePartnerHoverAnimation();

		//before hover
		String before = button.getCssValue("transform");

		home.hoverOnElement(button);

		//after hover
		String after = button.getCssValue("transform");

		System.out.println("before "+before+" after "+after);

		//validation
		Assert.assertNotEquals(before, after);

	}


	@Test
	public void testViewAllBlogsButton() {

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickBlogsVlogs();

		home.clickViewAllBlogsButton();

		//validation
		Assert.assertTrue(driver.getCurrentUrl().contains("blogs-settlement"), "Url Mismatch");

	}

	@Test
	public void testNavigationBug_FromOurOfferingPage() {

		//Bug 1
		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.clickBlogsVlogs();

		home.clickViewAllBlogsButton();

		home.returnToOurOfferingPage();

		Assert.assertTrue(driver.getPageSource().contains("AccessDenied"), "BUG : AccessDenied error page is Displayed");

	}

	@Test
	public void testCalculateMySavingField() {

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.enterLoanNumber("100000");

		home.clickCalculateMySavingsButton();

		home.enterNameAndNumber("robot" , "1234567890");

		home.clickRevealMySavingButton();

		//Validation
		String msg = home.getSuccessMsg();

		Assert.assertTrue(msg.contains("Thank you"));

	}

	@Test
	public void testConsolidationCalculator() {

		settlementPage home = new settlementPage(driver);

		home.clickToSettlementPage();

		home.fillConsolidationCalculator("100000", "400", "60000", "10000");

		home.clickCheckEligibilityButton();

		home.fillConsolidationEligibilityform("robot", "1234567890");

		home.clickRevealMyResultButton();

		//validation
		String textMessage = home.getConsolCalcSuccessMessage();

		Assert.assertTrue(textMessage.contains("Thank you"));


	}
}

