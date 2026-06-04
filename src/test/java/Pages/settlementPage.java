package Pages;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class settlementPage {

	WebDriver driver;

	public settlementPage(WebDriver driver) {
		this.driver = driver;
	}

	//locators
	By settlementPage = By.xpath("//a[@href = '/settlement']");
	By activeSlide = By.xpath("//div[contains(@class,'page-banner__slide--active')]");;
	By sliderButton = By.xpath("//div[contains(@class,'page-banner__slide--active')]//a");
	//locators for intake-form
	By nameInput = By.xpath("//input[@placeholder = 'Type your name...']");
	By loanInput = By.xpath("//input[@placeholder = 'Type Total Outstanding of all Loans...']");
	By locationInput = By.xpath("//input[@placeholder = 'Type your City...']");
	By mobileNumberInput = By.xpath("//input[@placeholder = 'Type your Mobile Number...']");
	By submitButton = By.xpath("//div[contains(@class , 'form-actions')]//button[@type = 'submit']");
	By whatsappButton = By.xpath("//a[contains(@href , 'https://wa.me/')]");
	By successMessage = By.xpath("//div[contains(@class , 'success-banner visible')]");
	//our offering page
	By ourOffering = By.xpath("//a[@href = '#protection']");
	//Success Stories page
	By successStories = By.xpath("//a[@href = '#testimonials']");
	//Partner program page
	By partnerProgram = By.xpath("//a[@href = '#partner-program']");
	By becamePartnerButton = By.xpath("//a[@href = '/referral']");
	//BlogsVlogs page
	By blogsVlogs = By.xpath("//a[@href = '#knowledge']");
	//View all Blogs button
	By allBlogs = By.xpath("/blogs-settlement");
	By viewAllBlogsButton = By.xpath("//a[@href = '/blogs-settlement']");
	By ourOfferingPageReturnButton = By.xpath("//a[@href = 'settlement.html#protection']");
	//Calculate Field
	By loanNumber = By.id("calc-loan-input"); 
	By calculateMySavingsButton = By.id("calc-next-btn");
	By enterName = By.xpath("//form[@id = 'calc-form']//input[@placeholder = 'Enter your name']");
	By mobNumber = By.xpath("//form[@id = 'calc-form']//input[@placeholder = 'Enter your number']");
	By revealMySavingsButton = By.xpath("//form[@id='calc-form']//button[@type='submit']");
	By successMsg = By.xpath("//span[@class = 'success-banner__text']");
	//consolidation calculator
	By totalLoanOutStandingField = By.id("consol-loan");
	By cibilScore = By.id("consol-cibil");
	By monthlyIncome = By.id("consol-income");
	By monthlyEmi = By.id("consol-emi");
	By checkEligibilityButton = By.id("consol-next-btn");
	By consolFormName = By.xpath("//form[@id = 'consol-form']//input[@name = 'name']");
	By consolFormNumber = By.xpath("//form[@id = 'consol-form']//input[@name = 'phone']");
	By revealMyResultButton = By.xpath("//form[@id = 'consol-form']//button[@type = 'submit']");
	By ConsolCalcSuccessMessage = By.xpath("//div[contains(@class , 'success-banner visible')]");



	public void clickToSettlementPage() {
		driver.findElement(settlementPage).click();
	}

	public String getActiveSlideText() {
		return driver.findElement(activeSlide).getText();
	}

	//header section
	public List<WebElement> getAllElements() {
		List<WebElement> headers = driver.findElements(By.xpath("//ul[@class = 'nav__links']//a"));
		return headers;
	}

	//slider field
	public void clickSliderButton() {
		driver.findElement(sliderButton).click();
	}

	//intake-form filling methods
	public void enterName(String name) {
		driver.findElement(nameInput).sendKeys(name);
	}

	public void enterLoanAmount(String amount) {
		driver.findElement(loanInput).sendKeys(amount);
	}

	public void enterCity(String city) {
		driver.findElement(locationInput).sendKeys(city);
	}

	public void enterMobileNumber(String mobNum) {
		driver.findElement(mobileNumberInput).sendKeys(mobNum);
	}

	public void fillIntakeForm(String name, String amount, String city, String mobNum) {
		enterName(name);
		enterLoanAmount(amount);
		enterCity(city);
		enterMobileNumber(mobNum);
	}

	public void clickSubmitButtonUsingKeyboard() {

		WebElement button = driver.findElement(submitButton);
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		js.executeScript("arguments[0].click();", button);
	}

	public void clickWhatsappButton() {
		WebElement button = driver.findElement(whatsappButton);
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		js.executeScript("arguments[0].click();", button);
	}

	public void openNewWindowHandle() {

		Set<String> windowHandle = driver.getWindowHandles();
		List<String> myNewWindowHandle = new ArrayList<String>(windowHandle);
		driver.switchTo().window(myNewWindowHandle.get(1));
	}

	public String getSuccessMessage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
		return message.getText();
	}

	//Our offering page hover test methods
	public void clickToOurOfferingPage() {
		driver.findElement(ourOffering).click();
	}

	public List<WebElement> getAllBoxElements() {
		List<WebElement> boxes = driver.findElements(By.xpath("//section[@id='protection']//span/ancestor::div[2]"));
		return boxes;
	}

	//Action method
	public void hoverOnElement(WebElement e) {
		Actions builder = new Actions(driver);
		builder.moveToElement(e).perform();
	}

	//Success Stories hover test method
	public void clickToSuccessStories() {
		driver.findElement(successStories).click();
	}

	public List<WebElement> getAllBoxesInSuccessStories() {
		List<WebElement> boxes = driver.findElements(By.xpath("//div[@class = 'testimonial-card']"));
		return boxes;
	}

	//Partner program page methods
	public void clickToPartnerProgram() {
		driver.findElement(partnerProgram).click();
	}

	public void clickToBecamePartnerButton() {

		WebElement button = driver.findElement(becamePartnerButton);
		Actions builder = new Actions(driver);
		builder.moveToElement(button).click().perform();
	}

	public WebElement testBecamePartnerHoverAnimation() {
		WebElement button = driver.findElement(becamePartnerButton);
		return button;
	}

	//Blogs Vlogs page methods
	public void clickBlogsVlogs() {
		driver.findElement(blogsVlogs).click();
	}


	//ViewAllBlogsButton Method
	public void clickViewAllBlogsButton() {

		WebElement viewBlogButton = driver.findElement(viewAllBlogsButton);
		Actions builder = new Actions(driver);
		builder.moveToElement(viewBlogButton).click().perform();

	}

	public void returnToOurOfferingPage() {
		driver.findElement(ourOfferingPageReturnButton).click();
	}

	//Calculate My Savings
	public void enterLoanNumber(String loanAmount) {

		driver.findElement(loanNumber).sendKeys(loanAmount);
	}

	public void clickCalculateMySavingsButton() {

		WebElement button =  driver.findElement(calculateMySavingsButton);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(calculateMySavingsButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

	}

	public void enterNameAndNumber(String name, String mobNum) {

		driver.findElement(enterName).sendKeys(name);
		driver.findElement(mobNumber).sendKeys(mobNum);
	}

	public void clickRevealMySavingButton() {

		WebElement savingsButton =  driver.findElement(revealMySavingsButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(savingsButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", savingsButton);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", savingsButton);
	}

	public String getSuccessMsg() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg));
		return message.getText();
	}

	//Consolidation Calculator

	public void fillConsolidationCalculator(String loanAmount , String cibilScoreValue, String income, String emi) {

		driver.findElement(totalLoanOutStandingField).sendKeys(loanAmount);
		driver.findElement(cibilScore).sendKeys(cibilScoreValue);
		driver.findElement(monthlyIncome).sendKeys(income);
		driver.findElement(monthlyEmi).sendKeys(emi);
	}

	public void clickCheckEligibilityButton() {

		WebElement eligibilityButton =  driver.findElement(checkEligibilityButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(eligibilityButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", eligibilityButton);
	}

	public void fillConsolidationEligibilityform(String name, String Number) {

		driver.findElement(consolFormName).sendKeys(name);
		driver.findElement(consolFormNumber).sendKeys(Number);
	}

	public void clickRevealMyResultButton() {

		WebElement resultButton =  driver.findElement(revealMyResultButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(resultButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", resultButton);
	}

	public String getConsolCalcSuccessMessage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
		return message.getText();
	}

}
