package Pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class footerSectionPage {

	WebDriver driver;

	public footerSectionPage(WebDriver driver) {
		this.driver = driver;
	}



	// locators
	By termsAndCon = By.xpath("//a[@href = '/terms-and-conditions']");
	By privacyAndPolicy = By.xpath("//a[@href = '/privacy-policy']");

	//social Handles
	By instagram = By.xpath("//a[@href = 'https://www.instagram.com/resolve360.in']");
	By facebook = By.xpath("//a[@href = 'https://www.facebook.com/people/Resolve360-India/61585998238720/#']");
	By youtube = By.xpath("//a[@href = 'https://youtube.com/@resolve360india?si=sEFEfzattXVqH5w7']");
	By linkedIn = By.xpath("//a[@href = 'https://www.linkedin.com/company/resolve-360/']");




	public void clickTermsAndCondition() {

		WebElement terms =  driver.findElement(termsAndCon);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", terms);

	}

	public void clickPrivacyAndPolicy() {

		WebElement policy =  driver.findElement(privacyAndPolicy);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", policy);
	}



	//Social Handles

	public void clickInstagram() {

		WebElement insta =  driver.findElement(instagram);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", insta);
	}

	public void clickFacebook() {

		WebElement fb =  driver.findElement(facebook);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", fb);
	}

	public void clickYoutube() {

		WebElement yt =  driver.findElement(youtube);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", yt);
	}

	public void clickLinkedIn() {

		WebElement linked =  driver.findElement(linkedIn);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", linked);
	}


	public void openNewWindowHandle() {

		Set<String> windowHandle = driver.getWindowHandles();
		List<String> myNewWindowHandle = new ArrayList<String>(windowHandle);
		driver.switchTo().window(myNewWindowHandle.get(1));
	}

}
