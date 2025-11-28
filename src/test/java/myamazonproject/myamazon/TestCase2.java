//Verify login is successfull wit correct email id and password//
package myamazonproject.myamazon;
import org.testng.annotations.Test;

public class TestCase2 extends LanchandQuit
{
	@Test
	public void logintoamazon()
	{
		HomePage h1 = new HomePage(driver);
		h1.accountandlist();
		h1.signining();
		
		LoginPage l1 = new LoginPage(driver);
		l1.entermyphonenumbertologin();
		l1.continueclicking();
		l1.enteringpasswords();
		l1.clicklogin();
		
	}

}
