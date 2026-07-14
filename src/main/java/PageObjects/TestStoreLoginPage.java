package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TestStoreLoginPage {
	WebDriver driver;
	
	public TestStoreLoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By email= By.cssSelector("input[id='field-email']");
	By password= By.cssSelector("input[id='field-password']");
	By loginBtn= By.cssSelector("button[id='submit-login']");
	
	public WebElement getEmail()
	{
		return driver.findElement(email);
	}
	
	public WebElement getPassword()
	{
		return driver.findElement(password);
	}
	
	public WebElement getLoginBtn()
	{
		return driver.findElement(loginBtn);
	}
	

}
