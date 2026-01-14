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
import org.testng.annotations.Test;

public class CreateOrg {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		
		FileInputStream file = new FileInputStream("D:\\Tekpyramid\\Eclipse\\WorkSpace\\Vtiger_App\\Data\\CommonData.properties");
		Properties prop = new Properties();
		prop.load(file);
		
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("username");
		String PW = prop.getProperty("password");

		WebDriver driver;
		if (BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver= new ChromeDriver();
		}else if (BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else
			driver =new ChromeDriver();
		
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		FileInputStream file1 = new FileInputStream("D:\\Tekpyramid\\Eclipse\\WorkSpace\\Vtiger_App\\Data\\TestScriptData.xlsx");
		  Workbook wb = WorkbookFactory.create(file1);
		 Random r = new Random();
		 int ranInt = r.nextInt(1000);
	
		String orgName = wb.getSheet("Organization").getRow(1).getCell(2).toString()+ranInt;
		driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PW);
		driver.findElement(By.id("submitButton")).submit();
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt=\"Create Organization...\"]")).click();
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"][1]")).click();
		
	 	String headerInfo = driver.findElement(By.className("dvHeaderText")).getText();
	 	
	 	if (headerInfo.contains(orgName)) {
			System.out.println(orgName+" is created successfully==pass");
		} else {
			System.out.println(orgName+" is not created successfully==fail");
		Thread.sleep(3000);
			
		//signOut
				WebElement signOut = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"));
				Actions act = new Actions(driver);
				act.moveToElement(signOut).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				
				driver.close();
		
		}	 
		
		
	}

}
