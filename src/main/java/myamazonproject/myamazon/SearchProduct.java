package myamazonproject.myamazon;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProduct 
{
	WebDriver driver;
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	WebElement searchanitem;
	
	@FindBy(xpath="//span[@class='a-button-text a-declarative']")
	WebElement selectsort;
	
	@FindBy(xpath="//ul[@class='a-nostyle a-list-link']/li[2]")
	WebElement selectlowtohigh;
	
	
	public void searchanyproduct()
	{
		searchanitem.sendKeys("samsung s25 ultra" +Keys.ENTER);
		
	}
	public void selectingsort()
	{
		selectsort.click();
		
	}
	public void selectsortfilters()
	{
		selectlowtohigh.click();
	}
	public SearchProduct(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

}
