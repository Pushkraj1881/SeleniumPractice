package com.crm.Pom;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import javax.lang.model.util.Elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AdminElementsPOM {
	
	public AdminElementsPOM (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	// For Admin
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement admin;
	public void admin() {
		admin.click();
		System.out.println("admin clicked");
	}
	
	//+Add Button
	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement addButton;
	public void addAdmin() {
		addButton.click();
	}

//==========ADMIN ROLE DROPDOWN============
	@FindBy(xpath = "//label[text()='User Role']/following::div[@class='oxd-select-text-input'][1]")
	private WebElement userRoleDropdown;

	@FindBy(xpath = "//div[@role='listbox']//span[text()='Admin']")
	private WebElement adminRoleOption;

	public void selectUserRoleAdmin() {
	    userRoleDropdown.click();
	    adminRoleOption.click();
	}
	
	
//==========ADMIN STATUS DROPDOWN============
	@FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
	private WebElement userStatusDropDown;
	
	@FindBy(xpath = "//div[@role='listbox']//span[text()='Enabled']")
	private WebElement enableUserStatus;
	
	@FindBy(xpath = "//div[@role='listbox']//span[text()='Disabled']")
	private WebElement disabled_UserStatus;
	
	public void selectStatus(String status) {
	    userStatusDropDown.click();
	    if (status.equalsIgnoreCase("Enabled")) {
	        enableUserStatus.click();
	    } else if (status.equalsIgnoreCase("Disabled")) {
	        disabled_UserStatus.click();
	    }
	}
	
//==========ADMIN Password Fields============
	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement password;
	public void setPassword(String pass) {
		password.sendKeys(pass);
	}
//===========Confirm Password============
	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement cnfrmPass;
	public void confirmPass(String pass) {
		cnfrmPass.sendKeys(pass);
	}
	
//============EMP Name==============
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement empName;
	public void empName(String name) throws InterruptedException, AWTException {
		empName.sendKeys(name);
		Thread.sleep(5000);
	    Robot r = new Robot();
	    r.keyPress(KeyEvent.VK_DOWN);
	    r.keyRelease(KeyEvent.VK_DOWN);
	    r.keyPress(KeyEvent.VK_ENTER);
	    r.keyRelease(KeyEvent.VK_ENTER);
	}
	public void empName() {
		empName.click();
	}
	
//===========User Name============
	@FindBy(xpath = "//label[text()='Username']/following::div[1]/input[contains(@class,'oxd-input oxd-input--active')]")
	private WebElement userName;
	public void userName(String uName) {
		userName.sendKeys(uName);
	}
	
//===========Save Data========
	@FindBy(xpath = "//button[normalize-space()='Save']")
	private WebElement save;
	public void saveUser() {
		save.click();
	}
	
	
	
}
