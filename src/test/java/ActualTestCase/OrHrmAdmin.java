package ActualTestCase;

import static org.testng.Assert.fail;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OrHrmAdmin {
	public static void main(String[] args) throws InterruptedException {
		Random r = new Random();
		int num = r.nextInt(10000);
		
		String name = "raj"+num;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
		
		WebElement userRole = driver.findElement(By.xpath("//label[text()='User Role']/following::div[@class='oxd-select-text-input'][1]"));
		Actions act = new Actions(driver);
		act.click(userRole).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		WebElement status = driver.findElement(By.xpath("//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]"));
		act.click(status).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		WebElement password = driver.findElement(By.xpath("(//input[@type='password'])[1]"));
		password.sendKeys("Raj12345");
		WebElement employee = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
		employee.sendKeys("john");
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		WebElement user = driver.findElement(By.xpath("//label[text()='Username']/following::div[1]/input[contains(@class,'oxd-input oxd-input--active')]"));
		user.sendKeys(name);
		WebElement confirm_paswd = driver.findElement(By.xpath("(//input[@type='password'])[2]"));
		confirm_paswd.sendKeys("Raj12345");
		WebElement save = driver.findElement(By.xpath("//button[normalize-space()='Save']"));
		save.click();
		
		//verification
		
		try {
			driver.findElement(By.xpath("//div[text()='"+name+"']"));
			System.out.println("admin created successfully");
		} catch (Exception e) {
			System.out.println("admin is not creared");
			fail();
		}
		
		
	}
}
