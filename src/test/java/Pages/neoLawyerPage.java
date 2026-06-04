package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

public class neoLawyerPage {

	WebDriver driver;

	public neoLawyerPage(WebDriver driver) {
		this.driver = driver;
	}

	//Locators
	//Home page
	By neoLawyerPage = By.xpath("//a[@href = '/neolawyer']");
	By indianToggleButton = By.xpath("//button[text() = 'Indian']");
	By toggleButtonNRI = By.xpath("//button[text() = 'NRI']");

	//DropDown
	By dropDown = By.xpath("//div[@id = 'indianSearch']//div[@role = 'combobox']");
	By citySelector = By.id("citySelector");

	//Contact Us
	By contactUs = By.xpath("//a[@href = '#contact']");
	By yourName = By.xpath("//div[@id = 'contactFormFields']//input[@placeholder = 'Your Name']");
	By emailId = By.xpath("//div[@id = 'contactFormFields']//input[@placeholder = 'Email Address']");
	By mobileNumber = By.xpath("//div[@id = 'contactFormFields']//input[@type = 'tel']");
	By textArea = By.xpath("//div[@id = 'contactFormFields']//textarea[@name = 'message']");
	By contactSubmitBtn = By.id("contactSubmitBtn");
	By successMessage = By.xpath("//div[contains(@class , 'success-banner visible')]");

	//More from Resolve360
	By loanAndCyberPage = By.xpath("//section[@class = 'cross-market']//a");




	public void navigateToNeoLawyerPage() {

		driver.findElement(neoLawyerPage).click();
	}

	//Toggle button

	public void clickNRIToggleButton() {

		driver.findElement(toggleButtonNRI).click();
	}

	public void clickIndianToggleButton() {

		driver.findElement(indianToggleButton).click();
	}

	public String getAttributesInNRIButton() {

		String label = driver.findElement(toggleButtonNRI).getAttribute("class");
		System.out.println(label);
		return label;
	}

	public String getAttributesInIndianButton() {

		String label = driver.findElement(indianToggleButton).getAttribute("class");
		System.out.println(label);
		return label;
	}

	//Drop-Down Field

	public void clickDropDownBox() {

		driver.findElement(dropDown).click();
	}

	public String getAttributesInDropDown() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement dropDown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id = 'indianSearch']//div[@role = 'combobox']")));
		String label = dropDown.getAttribute("aria-expanded");
		System.out.println(label);
		return label;
	}

	public void selectCity(String cityName) {


		WebElement dropdown = driver.findElement(dropDown);
		dropdown.click();

		driver.findElement(By.xpath("//option[contains(text(),'DELHI')]")).click();

	}

	public String getSelectCityName() {

		return driver.findElement(citySelector).getText();
	}


	//Contact Us

	public void clickContactUs() {

		driver.findElement(contactUs).click();
	}

	public void fillContactUsForm(String name, String email, String mobNo, String text) {

		driver.findElement(yourName).sendKeys(name);
		driver.findElement(emailId).sendKeys(email);
		driver.findElement(mobileNumber).sendKeys(mobNo);
		driver.findElement(textArea).sendKeys(text);
	}

	public void clickSubmitButton() {

		WebElement submitBtn =  driver.findElement(contactSubmitBtn);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(submitBtn));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
	}

	public String getSuccessMessage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
		return message.getText();
	}


	//More from Resolve360

	public List<WebElement> getAllElmenetBoxes(){

		List<WebElement> boxes = driver.findElements(loanAndCyberPage);
		return boxes;
	}


	//javaScript method
	public void javaScriptMethodAndWaitMethod(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);

	}


}
