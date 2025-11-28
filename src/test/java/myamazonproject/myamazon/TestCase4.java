//Check if user can edit ther profile information successfully//

package myamazonproject.myamazon;
import org.testng.annotations.Test;

public class TestCase4 extends LanchandQuit
{
	@Test
	public void editingprofile()
	{
		
		HomePage h1 = new HomePage(driver);
		h1.accountandlist();
		h1.clicknewcus();
		
		LoginPage l1 = new LoginPage(driver);
		l1.entermyphonenumbertologin();
		l1.continueclicking();
		l1.enteringpasswords();
		l1.clicklogin();
		
	    ManageProfile m1 = new ManageProfile(driver);
	    m1.selectingaccandlist();
	    m1.clickingmanageprofile();
	    m1.clickingprofileview();
	    
	    EditProfile e1 = new EditProfile(driver);
	    e1.clickgender();
	    e1.selectgender();
	    e1.selectmalevlaue();
	    e1.savegender();

}
}
