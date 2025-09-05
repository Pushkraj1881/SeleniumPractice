package ListenersMethod;

import static org.testng.Assert.assertFalse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHrmUtility;

@Listeners(com.crm.Listeners.ScreenshotForFailedTestCase.class)
public class TakeScreenShot extends OrangeHrmUtility{

	@Test
	public void assignLeave() {
		WebElement assign = driver.findElement(By.xpath("//button[@title='Assign Leave']"));
		assertFalse(assign.isEnabled(),"assign leave is enabled defect is found");
		System.out.println("assign leave is disabled defect is not found");
	}
}
