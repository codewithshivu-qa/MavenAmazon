//adding item to cart//
package myamazonproject.myamazon;
import org.testng.annotations.Test;

public class TestCase6 extends LanchandQuit
{
	@Test
	public void addingitemtocart()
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
		
	    AddtoCart a1 = new AddtoCart(driver);
	    a1.addmyitemtocartpage();
	    
	    
		

}
}
