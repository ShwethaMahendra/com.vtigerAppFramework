package OrganizationTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CreateOrgWithPhoneNum {

	public static void main(String[] args) throws IOException {

		FileInputStream file = new FileInputStream(
				"D:\\Tekpyramid\\Eclipse\\WorkSpace\\Vtiger_App\\Data\\CommonData.properties");
		Properties prop = new Properties();
		prop.load(file);

		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("username");
		String PW = prop.getProperty("password");

		//generate the random number
		Random r = new Random();
		int ranInt = r.nextInt(1000);
		
		//read testScript data from Excel file
		FileInputStream file1 = new FileInputStream("D:\\Tekpyramid\\Eclipse\\WorkSpace\\Vtiger_App\\Data\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(file1);
		String orgName = wb.getSheet("Organization").getRow(4).getCell(2).toString() + ranInt;
		String phoneNum = wb.getSheet("Organization").getRow(7).getCell(3).toString();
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
		
		//Step1 : login to app
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	
		driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PW);
		driver.findElement(By.id("submitButton")).submit();

		//Step 2: navigate to Organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		//step 3: click on "create organization" button
		driver.findElement(By.xpath("//img[@alt=\"Create Organization...\"]")).click();
		
		//Step 3: enter all the details & create new organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.id("phone")).sendKeys(phoneNum);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"][1]")).click();

		// Verify Header msg Expected result
		String headerInfo = driver.findElement(By.className("dvHeaderText")).getText();
		if (headerInfo.contains(orgName)) {
			System.out.println(orgName + " is created successfully==pass");
		} else
			System.out.println(orgName + " is not created successfully==fail");

		// Verify the phone number
		if (phoneNum.equals(driver.findElement(By.id("dtlview_Phone")).getText())) {
			System.out.println(phoneNum + " is created successfully==pass");
		} else
			System.out.println(phoneNum + " is not created successfully==fail");

		 //signOut from app
		 WebElement signOut = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]")); 
		 Actions act = new Actions(driver);
		 act.moveToElement(signOut).perform();
		 driver.findElement(By.linkText("Sign Out")).click();
		 
		 //Close the browser
		  driver.close();
		  
		 
	}

}
