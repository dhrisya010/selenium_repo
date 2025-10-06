package day1;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demowebshop_moreexamples {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Dhrisya");
		driver.findElement(By.id("LastName")).sendKeys("Kesav");
		driver.findElement(By.xpath("//input[@id='gender-female']")).click();
		driver.findElement(By.id("Email")).sendKeys("dhrisyakesav3@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("123456");
		driver.findElement(By.name("ConfirmPassword")).sendKeys("123456");
		driver.findElement(By.xpath("//input[@value='Register']")).click();
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		File targetfile = new File("C:\\Users\\kesav\\eclipse-workspace\\AugustBatch_Selenium\\Screenshot\\capture2.png");
		sourcefile.renameTo(targetfile);
		Thread.sleep(10000);
		//driver.quit();

	}

}
