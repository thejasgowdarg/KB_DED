package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.Base;

public class LoginPage extends Base{
	
	@FindBy(xpath = "//select[@id=\"ddlFinYear\"]")
	WebElement financialyear;
	
	@FindBy(xpath = "//input[@id=\"txtUsername\"]")
	WebElement username;
	
	@FindBy(xpath = "//input[@id=\"txtPassword\"]")
	WebElement password;
	
	@FindBy(xpath = "//input[@id=\"btnLogin\"]")
	WebElement lgn;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
		
		
		
	}
	public void looooog() throws InterruptedException {
		financialyear.sendKeys("2022-23");
		username.sendKeys("admin");
		password.sendKeys("admin@009");
		lgn.click();
		Thread.sleep(4000);
		
		
	}

}

