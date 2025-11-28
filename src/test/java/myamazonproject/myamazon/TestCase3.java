//Ensure login fails with incorrect password and incorrect email//

package myamazonproject.myamazon;
import org.testng.annotations.Test;

public class TestCase3 extends LanchandQuit
{
	@Test
	public void loginincorrectemailandpassword()
	{
		HomePage h1 = new HomePage(driver);
		h1.accountandlist();
		h1.clicknewcus();
		
		LogPageInvalidCredentials lg1= new LogPageInvalidCredentials(driver);
        lg1.entermyphonenumbertologin();
        lg1.continueclicking();
        lg1.enteringpasswords();
        lg1.clicklogin();
}
}

