package smokeSuite.AmazonE2E;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Utility.ListenerLogic;
import Utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TC_04_LoginWishlistAddToCart extends BaseTest 
{
    @Test(retryAnalyzer=RetryLogic.class)
    public void addToCart() throws InterruptedException
    {
    	 Reporter.log("Browser is launched sucessfully");
		 HomePage h1 = new HomePage(driver);
		 h1.HoveroverAccountAndList(driver);
		 h1.ClickOnsignin();
		 
		 
		 LoginPage loginpage = new LoginPage(driver);
		 loginpage.enterusername();
		 loginpage.clickOnContinue();
		 loginpage.enterPassword();
		 loginpage.clickOnSignin();
		 Reporter.log("Login done sucessfully");
		 Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		 Reporter.log("Test Case 1 is passed");
		 
		h1.searchProduct(driver);
		Reporter.log("Searching the Product");
		SerachResult Result =new SerachResult(driver);
		Result.ClickOnFirstProduct();
		Reporter.log("Clicking on the first Product");
		Assert.assertEquals(driver.getWindowHandles().size()>1,true);
		Reporter.log("Test Case 3 is passed");
		
		Reporter.log("Product adding to WishList & Add to Cart");
		ProductPage pp =new ProductPage(driver);
		pp.WishList(driver);
		pp.closeicon();
		pp.Cart();
		Reporter.log("Test Case 4 is passed");
		
    }
}
