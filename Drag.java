package org.ictkerala.drag;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Drag {

	public static void main(String[] args) {
		ChromeOptions options =new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");
		
		WebDriver driver=new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/droppable");
		WebElement source=driver.findElement(By.id("draggable"));
		
		WebElement target=driver.findElement(By.id("droppable"));
		
		Actions obj=new Actions(driver);
		obj.dragAndDrop(source, target).perform();
		
//		obj.clickAndHold(source).moveToElement(target).release().perform();
		
		String str=target.getText();
		System.out.println(str);
		
		
		
		
		
		

	}

}
