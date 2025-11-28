//Test if a new user can successfully register//

package myamazonproject.myamazon;
import org.testng.annotations.Test;

public class TestCase1 extends LanchandQuit 
{
	@Test
	public void registertoamazon()
	{
		HomePage h1 = new HomePage(driver);
		h1.accountandlist();
		h1.clicknewcus();
		
		RegisterPage r1 = new RegisterPage(driver);
		r1.enterphno();
		r1.clickcontinue();
		r1.creatingauser();
		r1.enternewusername();
		r1.enteringpassword();
		r1.newusercreation();
	}

}
