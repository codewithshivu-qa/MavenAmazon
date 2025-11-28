package myamazonproject.myamazon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageProfile 
{
	WebDriver driver;
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	WebElement accsandlists;
	
	@FindBy(xpath="//button[@class='sc-fqkvVR sc-eulNck lajAPo kmtIpc']")
	WebElement manageprofile;
	
	@FindBy(xpath="//a[@class='sc-iGgWBj sc-fHjqPf fErbOa bdPZUm']")
	WebElement clickingviewprofile;

	
	public void selectingaccandlist()
	{
		Actions a1 = new Actions(driver);
		a1.moveToElement(accsandlists).perform();
	}
	public void clickingmanageprofile()
	{
		manageprofile.click();
	}
	public void clickingprofileview()
	{
		clickingviewprofile.click();
	}
	public ManageProfile(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

}
