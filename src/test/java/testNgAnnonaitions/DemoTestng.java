package testNgAnnonaitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoTestng {
	
	@Test
	
	public void test1()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
	}
	@Test
	
	public void VerifyFacebookWorking()
	{
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com");
	}

}
