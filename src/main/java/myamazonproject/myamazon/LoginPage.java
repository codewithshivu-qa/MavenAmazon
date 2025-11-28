package myamazonproject.myamazon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	@FindBy(xpath="//input[@id='ap_email_login']")
	WebElement enteringmyphno;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement clcikingconbutton;
	
	@FindBy(xpath="//input[@id='ap_password']")
	WebElement enterpws;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement clicksigninbutton;
	
	public void entermyphonenumbertologin()
	{
		enteringmyphno.sendKeys("7259695077");
	}
	
	public void continueclicking()
	{
		clcikingconbutton.click();
		
	}
	
	public void enteringpasswords()
	{
		enterpws.sendKeys("Spizz.9nBMTC");
	}
	public void clicklogin()
	{
		clicksigninbutton.click();
	}
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

}
