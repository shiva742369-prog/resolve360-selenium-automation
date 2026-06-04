package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class homePage {

	WebDriver driver;

	public homePage(WebDriver driver) {
		this.driver = driver;
	}

	//locators
	By returnToHomePage = By.xpath("//span[contains(text() , 'Resolve360')]/parent::a");

	public void clickHomePageLogo() {
		driver.findElement(returnToHomePage).click();
	}

	public List<WebElement> getAllElements() {
		List<WebElement> box = driver.findElements(By.xpath("//section[@id = 'services']//h3/ancestor::a"));
		return box;
	}



}
