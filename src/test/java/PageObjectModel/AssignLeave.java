package PageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AssignLeave {

	
	@FindBy(xpath = "//a[text()='Assign Leave']")
	private WebElement assignLeave;
	public void assignLeave() {
		assignLeave.click();
	}
}
