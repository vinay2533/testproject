package com.sample;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeSite {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
		
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			Thread.sleep(3000);
			driver.findElement(By.id("name")).sendKeys("vinay");
			Thread.sleep(2000);
			driver.findElement(By.id("email")).sendKeys("vinaynani253@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder=\"Enter Phone\"]")).sendKeys("9502664250");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//textarea[@class=\"form-control\"]")).sendKeys("202/c, bk guda, sr nagar , hyderabad, 500038");
			driver.findElement(By.name("gender")).click();
			driver.findElement(By.xpath("//input[@value=\"sunday\"]")).click();
			driver.findElement(By.xpath("//input[@value=\"wednesday\"]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//option[@value=\"india\"]")).click();
			driver.findElement(By.xpath("//option[@value=\"green\"][2]")).click();
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			driver.findElement(By.xpath("//a[@data-date=\"10\"]")).click();
			// driver.findElement(By.xpath("//input[@id=\"datepicker\"]")).sendKeys("09041997");
			
			
		

	}

}
