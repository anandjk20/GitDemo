package wings.anand.maven.mavenproject;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class L02_surefire {
	WebDriver driver;
	
	@Test
	public void testing()
	{
		Assert.assertEquals("demo", "demo");
	}

}
