package DataProvider;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v120.webauthn.model.Credential;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DwsLogin {

	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException{
		
		FileInputStream fis = new FileInputStream("E:\\JAVA SELENIUM\\ReadExcel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("Login");
		
		Object[][] obj = new Object[3][3];
		
		//dynamic reading
		int row = sh.getPhysicalNumberOfRows();
		int colmn = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row);
		System.out.println(colmn);
		for (int i = 0; i < obj.length; i++) {
			for (int j = 0; j < obj.length; j++) {
				obj[i][j]=sh.getRow(i).getCell(j).toString();
			}
		}
		
		
		
		
//		obj[0][0] = sh.getRow(0).getCell(0).toString();
//		obj[0][1] = sh.getRow(0).getCell(1).toString();
//		obj[0][2] = sh.getRow(0).getCell(2).toString();
//		obj[1][0] = sh.getRow(1).getCell(0).toString();
//		obj[1][1] = sh.getRow(1).getCell(1).toString();
//		obj[1][2] = sh.getRow(1).getCell(2).toString();
//		obj[2][0] = sh.getRow(2).getCell(0).toString();
//		obj[2][1] = sh.getRow(2).getCell(1).toString();
//		obj[2][2] = sh.getRow(2).getCell(2).toString();
		
		
		//obj[2][2] = "actualdata";
		
		return obj;
	}
	
	@Test(dataProvider = "getData")
	public void login(String user, String password,String credential) {
		String homepage = "https://demowebshop.tricentis.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(user);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		String actual_url = driver.getCurrentUrl();
		if(credential.equals("correct")) {
			assertEquals(homepage, actual_url,"login is unsuccessfull and bug is found");
				Reporter.log("Login is Successfull",true);
		}else {
			assertNotEquals(homepage, actual_url,"login is successfull and bug is found");
			Reporter.log("Login is Unsuccessfull",true);
		}
		driver.quit();
	}
}
