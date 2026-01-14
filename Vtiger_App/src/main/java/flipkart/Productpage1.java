package flipkart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productpage1 {
	@FindBy(xpath ="//input[@type='checkbox']/following-sibling::div[text()='Apple']")
	private WebElement applechek;
	public Productpage1(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
		}
	

}
