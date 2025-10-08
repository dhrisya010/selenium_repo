package day1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotation_examples
{
	
	@Test
	void m1()
	{
		System.out.println("This is Test Annotation");
	}
	
	@Test
	void m4()
	{
		System.out.println("This is Second Test case");
	}
	
	
	
    @AfterMethod
    void m2()
    {
    	System.out.println("This is After Method");
    }
    
    @BeforeMethod
    void m3()
    {
    	System.out.println("This is Before Method");
    }
    
    @AfterClass
    void afterclass()
    {
    	System.out.println("This is After Class");
    }
    
    @BeforeClass
    void beforeclass()
    {
    	System.out.println("This is Before Class");
    }
    
    @AfterSuite
    void aftersuite()
    {
    	System.out.println("This is After suite");
    }
    
    @BeforeSuite
    void beforesuite()
    {
    	System.out.println("This is Before suite");
    }
}
