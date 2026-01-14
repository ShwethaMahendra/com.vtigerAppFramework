package ContactTest;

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
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateContactWithSupportDateTest {

	public static void main(String[] args) throws IOException {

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

		FileInputStream file1 = new FileInputStream(
				"D:\\Tekpyramid\\Eclipse\\WorkSpace\\Vtiger_App\\Data\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(file1);
		String lastName = wb.getSheet("Contact").getRow(1).getCell(2).toString() + ranInt;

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

		// Step 2: navigate to Contact module
		driver.findElement(By.linkText("Contacts")).click();

		// step 3: click on "create organization" button
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();

		// Step 4: enter all the details & create contact
		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// Step 5 : verify the last name from the information header after saved

		String headerLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
		if (headerLastName.equals(lastName)) {
			System.out.println(lastName + " successfully created==pass");
		} else {
			System.out.println(lastName + " not created==fail");
		}

		
		 //signOut from app WebElement signOut =
		WebElement signOut = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"));
		 Actions act = new Actions(driver); act.moveToElement(signOut).perform();
		 driver.findElement(By.linkText("Sign Out")).click();
		  
		  //Close the browser driver.close();
		 driver.close(); 
		 
	}

}
