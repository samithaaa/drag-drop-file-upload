package org.ictkerala.drag;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileUpload {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");

		WebDriver driver=new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/upload-download");
		
		String filepath="C:\\Users\\Samitha Fathima\\OneDrive\\Pictures\\Desktop\\SDET\\Selenium\\sample.txt";
		WebElement uploadFile=driver.findElement(By.id("uploadFile"));
		uploadFile.sendKeys(filepath);
		
		WebElement uploadPath =driver.findElement(By.id("uploadedFilePath"));
		String str=uploadPath.getText();
		System.out.println(str);

	}

}
