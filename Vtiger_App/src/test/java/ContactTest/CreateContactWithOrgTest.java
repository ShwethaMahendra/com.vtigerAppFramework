package ContactTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.hssf.record.PageBreakRecord.Break;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateContactWithOrgTest {

	public static void main(String[] args) throws IOException, InterruptedException {

		FileInputStream file = new FileInputStream(
				"D:\\Tekpyramid\\Eclipse\\WorkSpace\\Vtiger_App\\Data\\CommonData.properties");
		Properties prop = new Properties();
		prop.load(file);

		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("username");
		String PW = prop.getProperty("password");

		Random r = new Random();
		int ranInt = r.nextInt(500);

		FileInputStream file1 = new FileInputStream("D:\\Tekpyramid\\Eclipse\\WorkSpace\\Vtiger_App\\Data\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(file1);
		String orgName = wb.getSheet("Contact").getRow(7).getCell(2).toString() + ranInt;
		String lastName = wb.getSheet("Contact").getRow(7).getCell(3).toString() + ranInt;
		wb.close();
		
		WebDriver driver;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else
			driver = new ChromeDriver();

		// Step1 : login to app
		driver.get(URL);	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PW);
		driver.findElement(By.id("submitButton")).submit();
		

		// Step 2: Create Organization in Org tab & navigate to Contact module
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt=\"Create Organization...\"]")).click();
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"][1]")).click();Thread.sleep(2000);
		
		WebElement cont = driver.findElement(By.xpath("//a[text()='Contacts']"));
		cont.click();

		// step 3: click on "create organization" button
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		
		// Step 4: enter all the details & create contact
		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.xpath("//input[@name=\"account_name\"]/following-sibling::img")).click();
	
		String parentWindow = driver.getWindowHandle();
		Set<String> allWIndowHandle = driver.getWindowHandles(); //it stores window in random order
		int windowsSize = allWIndowHandle.size();
		System.out.println(windowsSize);
//		//iterate using for each loop		
//		for(String handle :allWIndowHandle) {
//			if(!handle.equals(parentWindow)) {
//				driver.switchTo().window(handle);
//					break;
//			}
//		}
		 //iterate windows using while loop
		Iterator<String> it = allWIndowHandle.iterator();
		while(it.hasNext()) {
			String windowId = it.next();
			driver.switchTo().window(windowId);
			
			String currectWindow = driver.getCurrentUrl();
			if(currectWindow.contains("Accounts&action"))
				break;
		}
		driver.findElement(By.id("search_txt")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'"+orgName+"')]")).click();
		driver.switchTo().window(parentWindow);
		
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		// Step 5 : verify the last name from the information header after saved

		String headerLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
		if (headerLastName.equals(lastName)) {
			System.out.println(lastName + " successfully created==pass");
		} else {
			System.out.println(lastName + " not created==fail");
		}

		 String actOrgSelected = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		 System.out.println(actOrgSelected); //there space in o/p so use trim method 
		 
		 if(actOrgSelected.trim().equals(orgName)) {
			 System.out.println(orgName+" got selected==Pass");
		 }else
			 System.out.println(orgName +" not selected==Fail");
		 
		 
//		 if(actOrgSelected.contains(orgName)) {
//			 System.out.println(orgName+" got selected==Pass");
//		 }else
//			 System.out.println(orgName +" not selected==Fail");
		 
		 //signOut from app WebElement signOut =
		WebElement signOut = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"));
		 Actions act = new Actions(driver); act.moveToElement(signOut).perform();
		 driver.findElement(By.linkText("Sign Out")).click();
		  
		  //Close the browser driver.close();
		 driver.close(); 
		 
	}

}
