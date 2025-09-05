package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.Pom.Elements;

public class ReadLogin {

	@Test
	public void test1() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		Elements ele = new Elements(driver);
//		using Private 
		ele.username("Admin");
		ele.password("admin123");
		ele.login_button();

		//For searchField
		ele.searchField();
		
		//ele.searchField("PIM");
		//ele.clear_serachField();
		
//		For admin
		String main = driver.getCurrentUrl();
		System.out.println(main);
		ele.admin();
		String window = driver.getCurrentUrl();
		System.out.println(window);
		
		ele.pim();
		
		ele.clickLeave();
		ele.clickTime();
		ele.clickIcon();
		ele.clickLogout();
	}
}
