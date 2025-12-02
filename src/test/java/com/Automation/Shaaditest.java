package com.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shaaditest {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
		
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.shaadi.com/?ptnr=sribrnext03&aff_url_param=g&gad_source=1&gad_campaignid=19643314746&gbraid=0AAAAAD-UhHestoU2OqNWMYGrNt2oQktsV&gclid=CjwKCAjwx-zHBhBhEiwA7Kjq67TscE5AEwhSDGOcZR4-Pdp3TJXVZP9aBCSeGMR_P5W3m5IhW_772xoCYccQAvD_BwE");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebElement e1 = driver.findElement(By.xpath("//button[text()='Find Your Match']"));
			e1.click();
			WebElement e2 =driver.findElement(By.xpath("//span[text()='Myself']"));
			e2.click();
		

	}

}
