package myamazonproject.myamazon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
	WebDriver driver;
	@FindBy(xpath="//input[@name='email']")
	WebElement entermobileno;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement continuebutton;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement proceednewuser;
	
	@FindBy(xpath="//input[@id='ap_customer_name']")
	WebElement enternewuname;
	
	@FindBy(xpath="//input[@id='ap_password']")
	WebElement enterpw;
	
	@FindBy(xpath="//input[@id='continue']")
	WebElement clickingnewusercreation;
	
	public void enterphno()
	{
		entermobileno.sendKeys("7259695077");
	}
	public void clickcontinue()
	{
		continuebutton.click();
	}
	public void creatingauser()
	{
		proceednewuser.click();
	}
	
	public void enternewusername()
	{
		enternewuname.sendKeys("Mourya");
	}
	public void enteringpassword()
	{
		enterpw.sendKeys("Spizz.9nBMTC");
	}
	public void newusercreation()
	{
		clickingnewusercreation.click();
	}
	
	
	
	
	
	
	public RegisterPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

}
