package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import flipkart.Flipkartpom;

public class Practice1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.get("https://www.flipkart.com/");
		Flipkartpom f=new Flipkartpom(driver);
		f.searchprod("iphone 17 pro"+Keys.ENTER);
		driver.findElement(By.xpath("//input[@type='checkbox']/following-sibling::div[text()='Apple']")).click();
		List<WebElement> prodlist = driver.findElements(By.className("RG5Slk"));
		int count = prodlist.size();
		for(int i=0;i<count;i++)
		{
			String prod = prodlist.get(i).getText();
			System.out.println(prod);
		}
	   driver.navigate().back();
	   driver.navigate().back();
	   driver.findElement(By.className("b3wTlE")).click();
	   f.getSrchtxt().sendKeys("samsung s24 ultra"+Keys.ENTER);
		
	
	}

}
