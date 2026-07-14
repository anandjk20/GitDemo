package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import PageObjects.TestStoreLoginPage;

public class StoreLoginTest {
	@Test
	public void login() {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://teststore.automationtesting.co.uk/index.php?controller=authentication?back=https%3A%2F%2Fteststore.automationtesting.co.uk%2Findex.php");
		TestStoreLoginPage logPage = new TestStoreLoginPage(driver);
		logPage.getEmail().sendKeys("tester");
		logPage.getPassword().sendKeys("test2test");
		logPage.getLoginBtn().click();
	}

}
