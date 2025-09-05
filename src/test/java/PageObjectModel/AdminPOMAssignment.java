package PageObjectModel;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Pom.AdminElementsPOM;
import com.crm.Pom.Elements;

public class AdminPOMAssignment {

	@Test
	public void admin() throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		Elements ele = new Elements(driver);
		ele.username("Admin");
		ele.password("admin123");
		ele.login_button();
		
		AdminElementsPOM ad_ele = new AdminElementsPOM(driver);
		ad_ele.admin();
		ad_ele.addAdmin();
		// Select "Admin" in User Role  dropdown
	    ad_ele.selectUserRoleAdmin();
	    ad_ele.selectStatus("Enabled");
	    
	    ad_ele.empName();
	    ad_ele.empName("Timothy Lewis Amiano");
	    
	    ad_ele.userName("Dakota");
	    ad_ele.setPassword("Admin@123");
	    ad_ele.confirmPass("Admin@123");
	    ad_ele.saveUser();
	    Thread.sleep(3000);
	    
	}
}
