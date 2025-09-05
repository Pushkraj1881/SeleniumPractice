package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HelperMethod {

	@Test     (dependsOnMethods = {"dws","mi"} ) //(timeOut = 1000) //(priority = 2)
	public void Rcb() throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.royalchallengers.com/");
		driver.close();
	}
	
	
	@Test   (dependsOnMethods = "dws") //(priority = 1, invocationCount = 2, threadPoolSize = 3)
	public void mi() throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.mumbaiindians.com/");
		driver.close();
	}
	
	
	@Test    //(priority = 0, enabled = false)
	public void dws() throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		driver.close();
	}
}
