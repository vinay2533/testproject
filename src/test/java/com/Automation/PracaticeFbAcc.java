package com.Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracaticeFbAcc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		WebDriver Driver = new ChromeDriver();
		Driver.get("https://www.facebook.com/r.php?entry_point=login");
		Driver.manage().window().maximize();
	
		Driver.findElement(By.xpath("//input[@id=\"u_0_8_g0\"]")).sendKeys("vinY");
		//Driver.findElement(By.xpath("//input[@name=\"lastname\"] ")).sendKeys("nani");
		//Driver.findElement(By.xpath("//select[@id='day']/option[@value='5']")).click();
		//Driver.findElement(By.xpath("//select[@id='month']/option[@value='7'] ")).click();
		//Driver.findElement(By.xpath("//select[@id='year']/option[@value='1996'] ")).click();
		//Driver.findElement(By.xpath("//input[@value='2']")).click();
		//Driver.findElement(By.xpath("//input[@id=\"u_0_h_Gn\"]")).sendKeys("9502664250");
		//Driver.findElement(By.xpath("//input[@id=\"password_step_input\"] ")).sendKeys("vinay123");
		
		
		
	}

}
