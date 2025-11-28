package myamazonproject.myamazon;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EditProfile 
{
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//div[@class='accordion-trigger-content preview desktop']")
	WebElement clickingpreferreddepartment;
	
	@FindBy(xpath="//button[@class='attribute-action']")
	WebElement click_Add;
	
	
	
	
	@FindBy(xpath="/html/body/div[3]/div/div/div/div/div/div/div/div[2]/div/span/span/button")
	WebElement clickingsave;
	
	public void clickgender()
	{
		clickingpreferreddepartment.click();
	}
	
	public void selectgender()
	{
		click_Add.click();
	}

	public void selectmalevlaue()
	{
		
		 WebElement maleoption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Men']")));
	     maleoption.click();
		   
	}
	public void savegender()
	{
		clickingsave.click();
	}
	public EditProfile(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}

}
