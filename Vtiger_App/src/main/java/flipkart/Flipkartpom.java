package flipkart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Flipkartpom {
@FindBy(name="q")
private WebElement srchtxt;
public Flipkartpom(WebDriver driver)
{
	PageFactory.initElements(driver,this);
	}
public WebElement getSrchtxt() {
	return srchtxt;
}

public void searchprod(String proserch) {
	srchtxt.sendKeys(proserch);
}


}
