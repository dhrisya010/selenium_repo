package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownexamples {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		WebDriver driver;
		driver = new EdgeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		WebElement dropcountry = driver.findElement(By.name("birthday_day"));
		Select country = new Select(dropcountry);
		country.selectByVisibleText("3");
		//country.selectByIndex(0);
		//country.selectByValue(null);

	}

}
