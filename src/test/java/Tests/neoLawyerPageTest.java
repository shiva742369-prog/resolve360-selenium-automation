package Tests;


import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.neoLawyerPage;
import base.BaseTest;

public class neoLawyerPageTest extends BaseTest{

	@Test
	public void testToggleButtons() {

		neoLawyerPage home = new neoLawyerPage(driver);

		home.navigateToNeoLawyerPage();

		home.clickNRIToggleButton();

		Assert.assertTrue(home.getAttributesInNRIButton().contains("active"));

		home.clickIndianToggleButton();

		Assert.assertTrue(home.getAttributesInIndianButton().contains("active"));
	}


	@Test
	public void testDropDown() {

		neoLawyerPage home = new neoLawyerPage(driver);

		home.navigateToNeoLawyerPage();

		home.clickDropDownBox();

		Assert.assertTrue(home.getAttributesInDropDown().contains("true"));
	}


	@Test
	public void testSelectCityField() {

		neoLawyerPage home = new neoLawyerPage(driver);

		home.navigateToNeoLawyerPage();

		home.selectCity("delhi");

		String cityName = home.getSelectCityName();

		System.out.println(cityName);

		Assert.assertTrue(cityName.contains("DELHI"));
	}


	@Test
	public void testContactUsFormField() {

		neoLawyerPage home = new neoLawyerPage(driver);

		home.navigateToNeoLawyerPage();

		home.clickContactUs();

		home.fillContactUsForm("robot", "robot6545@gmail.com", "9875642310", "Hi");

		home.clickSubmitButton();

		String message = home.getSuccessMessage();

		Assert.assertTrue(message.contains("Thank you"));
	}


	@Test
	public void testNavigateToLoanAndLawyerBoxField() {

		neoLawyerPage home = new neoLawyerPage(driver);

		home.navigateToNeoLawyerPage();

		String[] urlValues = {"/settlement", "/cybersafety"};

		List<WebElement> boxes = home.getAllElmenetBoxes();

		Assert.assertEquals(boxes.size(), 2,"box count is incorrect");

		for (int i = 0; i < boxes.size(); i++) {

			boxes = home.getAllElmenetBoxes();

			WebElement box = boxes.get(i);

			home.javaScriptMethodAndWaitMethod(box);

			Assert.assertTrue(driver.getCurrentUrl().contains(urlValues[i]));

			driver.get("https://www.resolve360.in/neolawyer");

		}
	}
}
