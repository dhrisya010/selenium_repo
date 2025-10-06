package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook_Automation {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		WebDriver driver;
		driver = new EdgeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		driver.findElement(By.name("firstname")).sendKeys("Dhrisya");
		driver.findElement(By.name("lastname")).sendKeys("Kesav");
		WebElement dropcountry = driver.findElement(By.name("birthday_day"));
		Select country = new Select(dropcountry);
		country.selectByVisibleText("3");
		WebElement dropcountry1 = driver.findElement(By.name("birthday_month"));
		Select country1 = new Select(dropcountry1);
		country1.selectByIndex(5);
		WebElement dropcountry2 = driver.findElement(By.name("birthday_year"));
		Select country2 = new Select(dropcountry2);
		country2.selectByValue("1993");
		driver.findElement(By.xpath("//input[@id='sex']")).click();
		driver.findElement(By.name("reg_email__")).sendKeys("dhrisya021@gmail.com");
		driver.findElement(By.name("reg_passwd__")).sendKeys("Kesav");
		driver.findElement(By.xpath("//button[@name='websubmit']")).click();
		Thread.sleep(10000);
		

	}

}
