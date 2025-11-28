package myamazonproject.myamazon;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtoCart 
{
	 WebDriver driver;
	 @FindBy(xpath="//button[@name='submit.addToCart'][1]")
	 WebElement addthisitemtocart;
	
	
	
	
	public void addmyitemtocartpage()
	{
		addthisitemtocart.click();
		

		
	}
	
	public AddtoCart(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
}
