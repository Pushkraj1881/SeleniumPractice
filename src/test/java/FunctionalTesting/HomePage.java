package FunctionalTesting;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHrmUtility;

public class HomePage extends OrangeHrmUtility {

	@Test (priority = 0)
	public void Search_Time() throws InterruptedException  {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Time");
		Thread.sleep(2000);
		WebElement time = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Time']")));
		time.click();
		Thread.sleep(2000);
	
	}
	
	@Test (priority = 1)
	public void assignValue() {
		driver.findElement(By.xpath("//button[@title='Assign Leave']")).click();
		
	}
	
	@Test (priority = 2)
	public void copyRightLink() throws InterruptedException {
		
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set<String> windows = driver.getWindowHandles();
		for(String str : windows) {
			System.out.println("In loop");
			driver.switchTo().window(str);
		}
		Thread.sleep(2000);
	}
}
