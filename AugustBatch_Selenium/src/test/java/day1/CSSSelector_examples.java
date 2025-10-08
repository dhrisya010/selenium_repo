package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector_examples {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().timeouts();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
	    driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Mobiles");
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Mobiles");
		Thread.sleep(10000);
		driver.quit();

	}

}



//tag  id    tag#id
//tag class   tag.classname
// tag attribute    tag[attribute = "value"]
// tag class attribute  tag.classname[attribute = "value"]