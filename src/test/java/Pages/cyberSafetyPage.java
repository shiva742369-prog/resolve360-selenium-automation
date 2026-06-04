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


public class cyberSafetyPage {

	WebDriver driver;

	public cyberSafetyPage(WebDriver driver) {
		this.driver = driver;
	}

	//Locators
	By cyberSafety = By.xpath("//a[@href = '/cybersafety']");
	By returnToHomePage = By.xpath("//a[@href = '#hero']");

	//Video Container
	By frame = By.xpath("//iframe[@id = 'vcIframe']");
	By playButton = By.xpath("//div[@class = 'plyr__controls']//button[@data-plyr = 'play']");
	By speakerButton = By.xpath("//div[@id = 'video-container']//button[@data-plyr = 'mute']");
	By volumeSlider = By.xpath("//div[@id = 'video-container']//input[@data-plyr = 'volume']");

	//Persona-card 
	By vardhmanGroupSlideNextButton = By.xpath("//div[@id = 'persona-deck']//div[@class = 'persona-card'][1]//button[@class = 'next-btn']");
	By vardhmanGroupBackButton = By.xpath("//div[@id = 'persona-deck']//div[@class = 'persona-card'][1]//button[@class = 'prev-btn']");
	By personaNextArrow = By.id("persona-next");
	By personaPrevArrow = By.id("persona-prev");

	//Our Offering Page
	By ourOffering = By.xpath("//a[@href = '#offerings']");
	By ourOfferingAllBoxes = By.className("offering-card");

	//Subscription plan
	By subPlan = By.xpath("//ul[@class = 'nav__links']//a[@href = '#pricing']");
	By qCyberShield = By.xpath("//a[@href = 'https://app.resolve360.in']");

	//Your Knowledge
	By blogsVlogs = By.xpath("//a[@href = '#blogs']");
	By blogsVlogsButton = By.xpath("//a[@href = '/blogs-cybersafety']");
	By subscribeQCyberShieldButton = By.xpath("//a[@href = '#pricing']//span");

	//More from Resolve360
	By loanAndNeoLawyerBoxes = By.xpath("//section[@id = 'contact']//a");


	//CyberSafety Page
	public void navigateToCyberPage() {

		driver.findElement(cyberSafety).click();
	}

	public void returnToHomePage() {

		driver.findElement(returnToHomePage).click();
	}


	//header section
	public List<WebElement> getAllElements() {
		List<WebElement> headers = driver.findElements(By.xpath("//ul[@class = 'nav__links']//a"));
		return headers;
	}

	//Video Field
	public void switchToIframe() {

		WebElement iFrame = driver.findElement(frame);
		driver.switchTo().frame(iFrame);
	}

	public void clickPlayButton() {

		WebElement play = driver.findElement(playButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(play));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", play);
		play.click();

	}

	public String getPlayButtonAttribute() {

		String label =  driver.findElement(playButton).getAttribute("aria-label");
		System.out.println(label);
		return label;
	}

	public void clickSpeakerButton() {

		WebElement speaker = driver.findElement(speakerButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(speaker));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", speaker);
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", speaker);

	}

	public String getSpeakerButtonAttribute() {

		String label =  driver.findElement(speakerButton).getAttribute("aria-pressed");
		System.out.println(label);
		return label;
	}

	//Persona-Card

	public void clickVardhmanGroupNextButton() {

		WebElement button = driver.findElement(vardhmanGroupSlideNextButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(button));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", button);
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", button);
	}

	public Boolean checkVardhmanGroupBackButtonIsEnable() {

		WebElement button = driver.findElement(vardhmanGroupBackButton);

		return button.isEnabled();
	}

	public void clickPersonaNextArrow() {

		WebElement nextArrow = driver.findElement(personaNextArrow);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(nextArrow));
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", nextArrow);
	}

	public void clickPersonaPrevArrow() {

		WebElement prevArrow = driver.findElement(personaPrevArrow);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(prevArrow));
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", prevArrow);
	}

	//Our Offering Page

	public void clickOurOffering() {

		driver.findElement(ourOffering).click();
	}

	public List<WebElement> getAllBoxElmenetsInOurOfferingField(){

		List<WebElement> boxes = driver.findElements(ourOfferingAllBoxes);
		return boxes;
	}

	//mouse hover method
	public void mouseHoverMethod(WebElement element) {

		Actions builder = new Actions(driver);
		builder.moveToElement(element).perform();
	}

	//javaScript method
	public void javaScriptMethodAndWaitMethod(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);

	}

	public void clickSubscriptionPlan() {

		driver.findElement(subPlan).click();
	}

	public void clickQCyberShieldButton() {

		WebElement cyberShield = driver.findElement(qCyberShield);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(cyberShield));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cyberShield);
	}

	public void openNewWindowHandle() {

		Set<String> windowHandle = driver.getWindowHandles();
		List<String> myNewWindowHandle = new ArrayList<String>(windowHandle);
		driver.switchTo().window(myNewWindowHandle.get(1));
	}

	//Your Knowledge Field

	public void clickBlogsVlogsHeaderSection() {

		driver.findElement(blogsVlogs).click();
	}


	public void clickBlogsVlogsButton() {

		WebElement blogVlog = driver.findElement(blogsVlogsButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(blogVlog));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", blogVlog);

	}

	public void clickSubscribeQCyberShieldButton() {

		WebElement cyberShield = driver.findElement(subscribeQCyberShieldButton);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(cyberShield));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cyberShield);
	}

	//More from Resolve360

	public List<WebElement> getAllElmenetBoxes(){

		List<WebElement> boxes = driver.findElements(loanAndNeoLawyerBoxes);
		return boxes;
	}

}
