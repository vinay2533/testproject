package com.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

public class FacebookTest {

	public static void main(String[] args)throws Throwable {
		// TODO Auto-generated method stub
		
		WebDriver  driver = new ChromeDriver();
				driver.get("https://www.facebook.com/");
				Thread.sleep(2000);
				driver.manage().window().maximize();
				
				WebElement e1 = driver.findElement(By.id("email"));
				WebElement pass = driver.findElement(By.id("pass"));
				e1.sendKeys("vinaynani123@gmail.com");
				Thread.sleep(3000);
				pass.sendKeys("vinay123");
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[@id=\"u_0_5_6x\"]")).click();
				
			      
				//driver.close();
		
		
		

	}

}
