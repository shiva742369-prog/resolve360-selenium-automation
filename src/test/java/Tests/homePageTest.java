package Tests;



import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.homePage;

import base.BaseTest;

public class homePageTest extends BaseTest{

	@Test
	public void checkBoxCount() {
		homePage home = new homePage(driver);

		String[] urlValues = {"settlement", "cybersafety", "neolawyer"};

		List<WebElement> boxes = home.getAllElements();

		Assert.assertEquals(boxes.size(), 3,"box count is incorrect");

		for (int i = 0; i < boxes.size(); i++) {

			boxes = home.getAllElements();

			boxes.get(i).click();

			Assert.assertTrue(driver.getCurrentUrl().contains(urlValues[i]));

			home.clickHomePageLogo();
			
			System.out.println("test run successfully " + i);

		}




	}
}
