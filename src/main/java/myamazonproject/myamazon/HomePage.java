package myamazonproject.myamazon;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	WebDriver driver;
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	WebElement accandlist;
	
	@FindBy(xpath="//a[@class='nav-a']")
	WebElement newcustomer;
	
	@FindBy(xpath="//span[@class='nav-action-inner']")
	WebElement signin;
	
	
	
	
	
	public void accountandlist()
	{
		Actions a1 = new Actions(driver);
		a1.moveToElement(accandlist).perform();
	}
	
	public void clicknewcus()
	{
		newcustomer.click();
	}
	public void signining()
	{
		signin.click();
	}
	
	
	
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	

}
