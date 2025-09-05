package com.crm.Pom;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Elements {

	public Elements (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
//	For Login
	@FindBy(xpath = "//input[@name='username']")
	//	public WebElement user;
	private WebElement user;
	
	@FindBy(name = "password")
	//	public WebElement password;
	private WebElement password;
	
	@FindBy(css = "button[type='submit']")
	//	public WebElement login_button;
	private WebElement login_button;
	
	public void username(String data) {
		user.sendKeys(data);
	}
	public void password(String data) {
		password.sendKeys(data);
	}
	public void login_button() {
		login_button.click();
	}
	
	
//	For Admin
	
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement admin;
	public void admin() {
		admin.click();
		System.out.println("admin clicked");
	}

//	For searchFiled
	@FindBy(xpath = "//input[@placeholder='Search']")
	private WebElement search;

	public void searchField() {
		search.click();
	}

	public void searchField(String data) {
		search.sendKeys(data);
	}
	
	
//	For PIM
	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pim;
	public void pim() {
		pim.click();
	}
	

//============For Leave===========
	@FindBy(xpath = "//span[text()='Leave']")
	private WebElement leave;
	public void clickLeave() {
		leave.click();
	}

	
	
//============For time============
	@FindBy(xpath = "//span[normalize-space()='Time']")
	private WebElement time;
	public void clickTime() {
		time.click();
	}
	
	
//ICON DROP DOWN MENU
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement userIcon;
	public void clickIcon() {
		userIcon.click();
	}
	
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;
	public void clickLogout() {
		logout.click();

}
	
}
