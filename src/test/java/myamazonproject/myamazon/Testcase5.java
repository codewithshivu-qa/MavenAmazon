//Verify searching with filters (eg, category,price range) fields with accurate fields//

package myamazonproject.myamazon;

import org.testng.annotations.Test;

public class Testcase5 extends LanchandQuit
{
	
	@Test
	public void searchproduct()
	{
		HomePage h1 = new HomePage(driver);
		h1.accountandlist();
		h1.signining();
		
		
		LoginPage l1 = new LoginPage(driver);
		l1.entermyphonenumbertologin();
		l1.continueclicking();
		l1.enteringpasswords();
		l1.clicklogin();
		
		
		SearchProduct s1 = new SearchProduct(driver);
		s1.searchanyproduct();
		s1.selectingsort();
		s1.selectsortfilters();
		
		
	}

}
